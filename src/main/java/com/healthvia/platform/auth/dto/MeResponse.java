// auth/dto/MeResponse.java
package com.healthvia.platform.auth.dto;

import com.healthvia.platform.auth.security.UserPrincipal;
import com.healthvia.platform.common.enums.UserRole;
import com.healthvia.platform.common.enums.UserStatus;

/**
 * Lightweight "who am I" payload for the current authenticated principal.
 * Shape mirrors the frontend {@code User} model so it can be consumed directly.
 */
public record MeResponse(
        String id,
        String email,
        String firstName,
        String lastName,
        UserRole role,
        boolean active) {

    public static MeResponse from(UserPrincipal principal) {
        return new MeResponse(
                principal.getId(),
                principal.getEmail(),
                principal.getFirstName(),
                principal.getLastName(),
                principal.getRole(),
                principal.getStatus() == UserStatus.ACTIVE);
    }
}
