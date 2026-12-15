package com.tim.tvschedule.domain.playlist.model;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

// TODO decouple and make a PlaylistDocument
@Document(collection = "playlists")
public class Playlist {
    @Id
    ObjectId id;
    PlaylistCreator creator;
    Instant createdAt;
    Instant updatedAt;
    String name;
    String description;
    List<ObjectId> programIds;

    public Playlist(
            PlaylistCreator creator,
            Instant createdAt,
            Instant updatedAt,
            String name,
            String description,
            List<ObjectId> programIds
    ) {
        this.creator = creator;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.name = name;
        this.programIds = programIds;
        this.description = description;
    }

    public static Playlist create(
            PlaylistCreator creator,
            String name,
            String description
    ) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Playlist name cannot be blank"
            );
        }

        Instant now = Instant.now();

        return new Playlist(
                creator,
                now,
                now,
                name,
                description,
                new ArrayList<>()
        );
    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public PlaylistCreator getCreator() {
        return creator;
    }

    public void setCreator(PlaylistCreator creator) {
        this.creator = creator;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<ObjectId> getProgramIds() {
        return programIds;
    }

    public void setProgramIds(List<ObjectId> programIds) {
        this.programIds = programIds;
    }
}
