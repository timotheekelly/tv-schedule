package com.tim.tvschedule.domain.user.repository;

import com.tim.tvschedule.domain.user.model.UserPreferences;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserPreferencesRepository extends MongoRepository<UserPreferences, ObjectId> {
}
