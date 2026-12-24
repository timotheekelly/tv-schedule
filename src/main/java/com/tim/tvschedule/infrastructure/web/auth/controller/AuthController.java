package com.tim.tvschedule.infrastructure.web.auth.controller;


import com.tim.tvschedule.application.user.server.UserService;
import com.tim.tvschedule.infrastructure.security.oauth.TelewavePrincipal;
import com.tim.tvschedule.infrastructure.web.auth.dto.UserResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/csrf")
    public CsrfToken csrf(CsrfToken token) {
        return token;
    }

    @GetMapping("/user")
    public ResponseEntity<?> getCurrentUser(
            @AuthenticationPrincipal TelewavePrincipal principal) {

        if (principal == null) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .build();
        }

        return userService.findById(principal.getUserId())
                .map(user -> ResponseEntity.ok(
                        new UserResponse(
                                user.getId().toHexString(),
                                user.getEmail(),
                                user.getUsername(),
                                user.getDisplayName(),
                                user.getPictureUrl()
                        )
                ))
                .orElseGet(() -> ResponseEntity
                        .status(HttpStatus.UNAUTHORIZED)
                        .build());
    }
}