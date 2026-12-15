package com.tim.tvschedule.domain.user.model;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

@Document(collection = "users")
@CompoundIndex(
        name = "identity_unique",
        def = "{'identities.issuer': 1, 'identities.subject': 1}",
        unique = true
)
public class User {

    @Id
    private ObjectId id;

    private String email;
    private String username;
    private String displayName;
    private String pictureUrl;

    private List<AuthIdentity> identities;

    private Instant createdAt;
    private Instant updatedAt;
    private Instant lastLoginAt;

    public User() {
    }

    public User(ObjectId id, String email, String username, String displayName, String pictureUrl, List<AuthIdentity> identities, Instant createdAt, Instant updatedAt, Instant lastLoginAt) {
        this.id = id;
        this.email = email;
        this.username = username;
        this.displayName = displayName;
        this.pictureUrl = pictureUrl;
        this.identities = identities;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.lastLoginAt = lastLoginAt;
    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getPictureUrl() {
        return pictureUrl;
    }

    public void setPictureUrl(String pictureUrl) {
        this.pictureUrl = pictureUrl;
    }

    public List<AuthIdentity> getIdentities() {
        return identities;
    }

    public void setIdentities(List<AuthIdentity> identities) {
        this.identities = identities;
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

    public Instant getLastLoginAt() {
        return lastLoginAt;
    }

    public void setLastLoginAt(Instant lastLoginAt) {
        this.lastLoginAt = lastLoginAt;
    }
}