package com.tim.tvschedule.infrastructure.security.oauth;

import com.tim.tvschedule.application.user.dto.AuthenticateUserCommand;
import com.tim.tvschedule.application.user.server.UserService;
import com.tim.tvschedule.domain.user.model.User;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;

@Service
public class CustomOidcUserService extends OidcUserService {

    private final UserService userService;

    public CustomOidcUserService(UserService userService) {
        this.userService = userService;
    }

    @Override
    public OidcUser loadUser(OidcUserRequest userRequest)
            throws OAuth2AuthenticationException {

        OidcUser oidcUser = super.loadUser(userRequest);

        AuthenticateUserCommand command =
                new AuthenticateUserCommand(
                        oidcUser.getIssuer().toString(),
                        oidcUser.getSubject(),
                        oidcUser.getEmail(),
                        oidcUser.getFullName(),
                        oidcUser.getPicture()
                );

        User user = userService.authenticate(command);

        return new TelewavePrincipal(oidcUser, user.getId());
    }
}