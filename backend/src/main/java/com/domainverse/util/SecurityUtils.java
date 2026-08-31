package com.domainverse.util;

import com.domainverse.security.UserPrincipal;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

public final class SecurityUtils {
    private SecurityUtils() {}

    public static Optional<Authentication> getAuthentication() {
        return Optional.ofNullable(SecurityContextHolder.getContext().getAuthentication());
    }

    public static Optional<UserPrincipal> getCurrentUser() {
        return getAuthentication()
                .filter(a -> a.getPrincipal() instanceof UserPrincipal)
                .map(a -> (UserPrincipal) a.getPrincipal());
    }

    public static Optional<Long> getCurrentUserId() {
        return getCurrentUser().map(UserPrincipal::getId);
    }

    public static Optional<String> getCurrentUsername() {
        return getCurrentUser().map(UserPrincipal::getUsername);
    }

    public static boolean hasRole(String role) {
        return getAuthentication()
                .map(a -> a.getAuthorities().stream()
                        .anyMatch(ga -> ga.getAuthority().equals("ROLE_" + role)
                                || ga.getAuthority().equals(role)))
                .orElse(false);
    }

    public static boolean isAuthenticated() {
        return getAuthentication()
                .map(Authentication::isAuthenticated)
                .orElse(false);
    }
}
