package com.tim.tvschedule.domain.user.repository;

import com.tim.tvschedule.domain.user.model.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.Optional;

public interface UserRepository
        extends MongoRepository<User, ObjectId> {

    @Query("""
        {
            'identities': {
                '$elemMatch': {
                    'issuer': ?0,
                    'subject': ?1
                }
            }
        }
        """)
    Optional<User> findByIdentity(
            String issuer,
            String subject
    );

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);

    Optional<User> findById(ObjectId id);
}