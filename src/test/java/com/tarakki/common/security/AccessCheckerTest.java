package com.tarakki.common.security;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.TestingAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AccessCheckerTest {

    private AccessChecker accessChecker;
    private UUID memberId;

    @BeforeEach
    void setUp() {
        SecurityContextHolder.clearContext();
        accessChecker = new AccessChecker();
        memberId = UUID.randomUUID();
    }

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void isSelf_shouldReturnTrueWhenAuthenticatedMemberMatchesTargetId() {
        SecurityContextHolder.getContext().setAuthentication(
                new TestingAuthenticationToken(memberId.toString(), null, "ROLE_PLATFORM_MEMBER"));

        assertTrue(accessChecker.isSelf(memberId));
    }

    @Test
    void isSelf_shouldReturnFalseWhenAuthenticatedMemberDoesNotMatchTargetId() {
        SecurityContextHolder.getContext().setAuthentication(
                new TestingAuthenticationToken(memberId.toString(), null, "ROLE_PLATFORM_MEMBER"));

        assertFalse(accessChecker.isSelf(UUID.randomUUID()));
    }

    @Test
    void isSelf_shouldReturnFalseWhenTargetIdIsNullOrCallerUnauthenticated() {
        assertFalse(accessChecker.isSelf(memberId));

        SecurityContextHolder.getContext().setAuthentication(
                new TestingAuthenticationToken(memberId.toString(), null, "ROLE_PLATFORM_MEMBER"));
        assertFalse(accessChecker.isSelf(null));
    }

    @Test
    void hasPermission_shouldReturnTrueWhenCallerHoldsAuthority() {
        SecurityContextHolder.getContext().setAuthentication(
                new TestingAuthenticationToken(memberId.toString(), null, PermissionCodes.CAN_LIST_ANY_MEMBER));

        assertTrue(accessChecker.hasPermission(PermissionCodes.CAN_LIST_ANY_MEMBER));
        assertFalse(accessChecker.hasPermission(PermissionCodes.CAN_READ_ANY_MEMBER_PROFILE));
    }

    @Test
    void hasPermission_shouldFailClosedWhenUnauthenticatedOrAnonymous() {
        assertFalse(accessChecker.hasPermission(PermissionCodes.CAN_LIST_ANY_MEMBER));

        SecurityContextHolder.getContext().setAuthentication(
                new AnonymousAuthenticationToken("key", "anonymousUser",
                        AuthorityUtils.createAuthorityList(PermissionCodes.CAN_LIST_ANY_MEMBER)));
        assertFalse(accessChecker.hasPermission(PermissionCodes.CAN_LIST_ANY_MEMBER));
    }

    @Test
    void hasRole_shouldMatchWithOrWithoutRolePrefix() {
        SecurityContextHolder.getContext().setAuthentication(
                new TestingAuthenticationToken(memberId.toString(), null, "ROLE_" + RoleCodes.PLATFORM_ADMIN));

        assertTrue(accessChecker.hasRole(RoleCodes.PLATFORM_ADMIN));
        assertTrue(accessChecker.hasRole("ROLE_" + RoleCodes.PLATFORM_ADMIN));
        assertFalse(accessChecker.hasRole(RoleCodes.PLATFORM_MEMBER));
        assertFalse(accessChecker.hasRole(null));
    }
}
