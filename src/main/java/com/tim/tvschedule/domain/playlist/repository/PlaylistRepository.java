package com.tim.tvschedule.domain.playlist.repository;

import com.tim.tvschedule.domain.playlist.model.Playlist;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PlaylistRepository extends MongoRepository<Playlist, ObjectId> {
    Playlist findByIdAndCreator_UserId(ObjectId id, String playlistCreatorUserId);
    List<Playlist> findByCreator_UserId(String playlistCreatorUserId);
}
