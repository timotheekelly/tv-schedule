package com.tim.tvschedule.infrastructure.security.oauth;

import org.bson.types.ObjectId;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;

public class TelewavePrincipal extends DefaultOidcUser {

    private final ObjectId userId;

    public TelewavePrincipal(OidcUser oidcUser, ObjectId userId) {
        super(
                oidcUser.getAuthorities(),
                oidcUser.getIdToken(),
                oidcUser.getUserInfo()
        );

        this.userId = userId;
    }

    public ObjectId getUserId() {
        return userId;
    }
}