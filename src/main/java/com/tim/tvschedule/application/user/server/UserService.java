package com.tim.tvschedule.application.user.server;

import com.tim.tvschedule.application.user.dto.AuthenticateUserCommand;
import com.tim.tvschedule.domain.user.model.AuthIdentity;
import com.tim.tvschedule.domain.user.model.User;
import com.tim.tvschedule.domain.user.repository.UserRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User authenticate(AuthenticateUserCommand command) {

        return userRepository.findByIdentity(
                        command.issuer(),
                        command.subject()
                )
                .map(this::updateLastLogin)
                .orElseGet(() -> createUser(command));
    }

    private User updateLastLogin(User user) {
        user.setLastLoginAt(Instant.now());
        return userRepository.save(user);
    }

    private User createUser(AuthenticateUserCommand command) {

        Instant now = Instant.now();

        User user = new User();

        user.setId(new ObjectId());
        user.setEmail(command.email());
        user.setDisplayName(command.displayName());
        user.setPictureUrl(command.pictureUrl());

        user.setIdentities(List.of(
                new AuthIdentity(
                        command.issuer(),
                        command.subject(),
                        now
                )
        ));

        user.setCreatedAt(now);
        user.setUpdatedAt(now);
        user.setLastLoginAt(now);

        return userRepository.save(user);
    }


    public Optional<User> findById(ObjectId userId) {
        return userRepository.findById(userId);
    }
}