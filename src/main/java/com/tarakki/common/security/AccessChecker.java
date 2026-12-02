package com.tarakki.common.security;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.UUID;

/**
 * Shared authorization helper exposed as the {@code access} bean for {@code @PreAuthorize} expressions.
 * All checks fail closed when authentication is missing or anonymous.
 */
public class AccessChecker {

    private static final String ROLE_PREFIX = "ROLE_";

    public boolean isSelf(UUID memberId) {
        if (memberId == null) {
            return false;
        }
        return CurrentMember.find()
                .map(currentId -> currentId.equals(memberId))
                .orElse(false);
    }

    public boolean hasPermission(String permission) {
        if (permission == null || permission.isBlank()) {
            return false;
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null
                || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            return false;
        }
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> permission.equals(authority.getAuthority()));
    }

    public boolean hasRole(String role) {
        if (role == null || role.isBlank()) {
            return false;
        }
        String expected = role.startsWith(ROLE_PREFIX) ? role : ROLE_PREFIX + role;
        return hasPermission(expected);
    }
}
