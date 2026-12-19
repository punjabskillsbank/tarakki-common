package com.tarakki.common.security;

/**
 * Canonical role names matching {@code roles.role_name} and platform defaults.
 */
public final class RoleCodes {

    private RoleCodes() {
    }

    public static final String PLATFORM_ADMIN = "PLATFORM_ADMIN";
    public static final String PLATFORM_MEMBER = "PLATFORM_MEMBER";

    public static final String ORG_OWNER = "ORG_OWNER";
    public static final String ORG_ADMIN = "ORG_ADMIN";
    public static final String ORG_MEMBER = "ORG_MEMBER";

    public static final String BOARD_ADMIN = "BOARD_ADMIN";
    public static final String BOARD_MEMBER = "BOARD_MEMBER";
    public static final String BOARD_VIEWER = "BOARD_VIEWER";
}
