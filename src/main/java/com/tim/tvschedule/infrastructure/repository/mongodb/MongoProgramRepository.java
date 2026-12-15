package com.tim.tvschedule.infrastructure.repository.mongodb;

import com.tim.tvschedule.domain.program.model.MediaType;
import com.tim.tvschedule.domain.program.model.Program;
import com.tim.tvschedule.domain.program.repository.ProgramRepository;
import org.bson.Document;
import org.springframework.data.mongodb.core.BulkOperations;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class MongoProgramRepository implements ProgramRepository {

    private static final String COLLECTION_NAME = "program_content";

    private final MongoTemplate mongoTemplate;

    public MongoProgramRepository(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public List<Program> findByTitle(String title) {

        Document searchStage = new Document("$search",
                new Document("index", "title_search")
                        .append("text", new Document("query", title)
                                .append("path", "title"))
        );

        Aggregation aggregation = Aggregation.newAggregation(
                _ -> searchStage,
                Aggregation.limit(20)
        );

        return mongoTemplate.aggregate(
                aggregation,
                COLLECTION_NAME,
                Document.class)
                .getMappedResults()
                .stream()
                .map(this::toProgramContent)
                .toList();
    }

    public List<Program> findByTitle(MediaType mediaType, String title) {

        Document searchStage = new Document("$search",
                new Document("index", "title_search")
                        .append("compound", new Document()
                                .append("must", List.of(
                                        new Document("text",
                                                new Document("query", title)
                                                        .append("path", "title"))
                                ))
                                .append("filter", List.of(
                                        new Document("equals",
                                                new Document("path", "mediaType")
                                                        .append("value", mediaType.name()))
                                ))
                        )
        );

        Aggregation aggregation = Aggregation.newAggregation(
                _ -> searchStage,
                Aggregation.limit(20)
        );

        return mongoTemplate.aggregate(
                        aggregation,
                        COLLECTION_NAME,
                        Document.class)
                .getMappedResults()
                .stream()
                .map(this::toProgramContent)
                .toList();
    }

    @Override
    public List<Program> findAll() {
        return mongoTemplate.find(new Query(), Document.class, COLLECTION_NAME)
                .stream()
                .map(this::toProgramContent)
                .toList();
    }

    @Override
    public List<Program> findByType(MediaType mediaType) {
        if (mediaType == null) {
            return findAll();
        }

        Query query = Query.query(Criteria.where("mediaType").is(mediaType));

        return mongoTemplate.find(query, Document.class, COLLECTION_NAME)
                .stream()
                .map(this::toProgramContent)
                .toList();
    }

    @Override
    public Optional<Program> findById(String id) {
        Query query = Query.query(Criteria.where("_id").is(id));

        Document document = mongoTemplate.findOne(
                query,
                Document.class,
                COLLECTION_NAME
        );

        if (document == null) {
            return Optional.empty();
        }

        return Optional.of(toProgramContent(document));
    }

    @Override
    public Program save(Program program) {
        mongoTemplate.save(program, COLLECTION_NAME);
        return program;
    }

    @Override
    public void saveAll(List<Program> programs) {
        for (Program program : programs) {
            save(program);
        }
    }

    @Override
    public void upsertAll(List<Program> programs) {
        if (programs.isEmpty()) {
            return;
        }

        BulkOperations bulkOps = mongoTemplate.bulkOps(
                BulkOperations.BulkMode.UNORDERED,
                Program.class,
                COLLECTION_NAME
        );

        for (Program program : programs) {
            Query query = Query.query(
                    Criteria.where("tmdbId").is(program.tmdbId())
                            .and("mediaType").is(program.mediaType())
            );

            Update update = new Update()
                    .setOnInsert("tmdbId", program.tmdbId())
                    .setOnInsert("mediaType", program.mediaType())
                    .set("title", program.title())
                    .set("releaseYear", program.releaseYear())
                    .set("overview", program.overview())
                    .set("posterUrl", program.posterUrl())
                    .set("backdropUrl", program.backdropUrl());

            if (program.streamingOptions() != null) {
                update.set("streamingOptions", program.streamingOptions());
            }

            if (program.genres() != null) {
                update.set("genres", program.genres());
            }

            if (program.tagline() != null) {
                update.set("tagline", program.tagline());
            }

            if (program.runtimeMinutes() != null) {
                update.set("runtimeMinutes", program.runtimeMinutes());
            }

            bulkOps.upsert(query, update);
        }

        bulkOps.execute();
    }

    @Override
    public List<Program> findByMediaTypeAndTmdbIdIn(
            MediaType mediaType,
            List<Long> tmdbIds
    ) {
        if (tmdbIds.isEmpty()) {
            return List.of();
        }

        Query query = Query.query(
                Criteria.where("mediaType").is(mediaType)
                        .and("tmdbId").in(tmdbIds)
        );

        return mongoTemplate.find(query, Program.class, COLLECTION_NAME);
    }


    @Override
    public void deleteById(String id) {
        Query query = Query.query(Criteria.where("_id").is(id));
        mongoTemplate.remove(query, COLLECTION_NAME);
    }

    @Override
    public void deleteAll() {
        mongoTemplate.remove(new Query(), COLLECTION_NAME);
    }

    @Override
    public Optional<Program> findByTmdbId(Long tmdbId) {
        Query query = Query.query(Criteria.where("tmdbId").is(tmdbId));

        Document document = mongoTemplate.findOne(
                query,
                Document.class,
                COLLECTION_NAME
        );

        if (document == null) {
            return Optional.empty();
        }

        return Optional.of(toProgramContent(document));
    }

    private Program toProgramContent(Document document) {
        return mongoTemplate.getConverter()
                .read(Program.class, document);
    }
}