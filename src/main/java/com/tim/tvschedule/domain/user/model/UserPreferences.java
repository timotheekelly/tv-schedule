package com.tim.tvschedule.domain.user.model;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.Set;

@Document(collection = "user_preferences")
public class UserPreferences {

    @Id
    private ObjectId userId;

    private String countryCode;
    private String timeZone;

    private Set<Long> streamingProviderIds;
    private Set<Long> preferredGenreIds;

    private boolean onboardingCompleted;

    private Instant updatedAt;

    public ObjectId getUserId() {
        return userId;
    }

    public void setUserId(ObjectId userId) {
        this.userId = userId;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getTimeZone() {
        return timeZone;
    }

    public void setTimeZone(String timeZone) {
        this.timeZone = timeZone;
    }

    public Set<Long> getStreamingProviderIds() {
        return streamingProviderIds;
    }

    public void setStreamingProviderIds(Set<Long> streamingProviderIds) {
        this.streamingProviderIds = streamingProviderIds;
    }

    public Set<Long> getPreferredGenreIds() {
        return preferredGenreIds;
    }

    public void setPreferredGenreIds(Set<Long> preferredGenreIds) {
        this.preferredGenreIds = preferredGenreIds;
    }

    public boolean isOnboardingCompleted() {
        return onboardingCompleted;
    }

    public void setOnboardingCompleted(boolean onboardingCompleted) {
        this.onboardingCompleted = onboardingCompleted;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}