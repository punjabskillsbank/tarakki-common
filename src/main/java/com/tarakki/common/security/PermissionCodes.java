package com.tarakki.common.security;

/**
 * Canonical permission codes matching {@code permissions.permission_name}.
 */
public final class PermissionCodes {

    private PermissionCodes() {
    }

    // Member & Auth
    public static final String CAN_READ_ANY_MEMBER_PROFILE = "CAN_READ_ANY_MEMBER_PROFILE";
    public static final String CAN_LIST_ANY_MEMBER = "CAN_LIST_ANY_MEMBER";
    public static final String CAN_REFRESH_SELF_AUTH_SESSION = "CAN_REFRESH_SELF_AUTH_SESSION";
    public static final String CAN_REVOKE_SELF_AUTH_SESSION = "CAN_REVOKE_SELF_AUTH_SESSION";

    // Organization
    public static final String CAN_CREATE_ORGANIZATION = "CAN_CREATE_ORGANIZATION";
    public static final String CAN_READ_ORGANIZATION = "CAN_READ_ORGANIZATION";
    public static final String CAN_UPDATE_ORGANIZATION = "CAN_UPDATE_ORGANIZATION";
    public static final String CAN_DELETE_ORGANIZATION = "CAN_DELETE_ORGANIZATION";
    public static final String CAN_LIST_ORGANIZATION_MEMBER = "CAN_LIST_ORGANIZATION_MEMBER";
    public static final String CAN_READ_ORGANIZATION_MEMBER = "CAN_READ_ORGANIZATION_MEMBER";
    public static final String CAN_INVITE_ORGANIZATION_MEMBER = "CAN_INVITE_ORGANIZATION_MEMBER";
    public static final String CAN_UPDATE_ORGANIZATION_MEMBER = "CAN_UPDATE_ORGANIZATION_MEMBER";
    public static final String CAN_REMOVE_ORGANIZATION_MEMBER = "CAN_REMOVE_ORGANIZATION_MEMBER";
    public static final String CAN_ASSIGN_ORGANIZATION_ROLE = "CAN_ASSIGN_ORGANIZATION_ROLE";
    public static final String CAN_OVERVIEW_ORGANIZATION_ADMIN = "CAN_OVERVIEW_ORGANIZATION_ADMIN";

    // Board
    public static final String CAN_CREATE_BOARD = "CAN_CREATE_BOARD";
    public static final String CAN_READ_BOARD = "CAN_READ_BOARD";
    public static final String CAN_LIST_BOARD = "CAN_LIST_BOARD";
    public static final String CAN_UPDATE_BOARD = "CAN_UPDATE_BOARD";
    public static final String CAN_DELETE_BOARD = "CAN_DELETE_BOARD";
    public static final String CAN_LIST_BOARD_MEMBER = "CAN_LIST_BOARD_MEMBER";
    public static final String CAN_READ_BOARD_MEMBER = "CAN_READ_BOARD_MEMBER";
    public static final String CAN_ADD_BOARD_MEMBER = "CAN_ADD_BOARD_MEMBER";
    public static final String CAN_UPDATE_BOARD_MEMBER = "CAN_UPDATE_BOARD_MEMBER";
    public static final String CAN_REMOVE_BOARD_MEMBER = "CAN_REMOVE_BOARD_MEMBER";
    public static final String CAN_ASSIGN_BOARD_ROLE = "CAN_ASSIGN_BOARD_ROLE";

    // Group
    public static final String CAN_CREATE_GROUP = "CAN_CREATE_GROUP";
    public static final String CAN_READ_GROUP = "CAN_READ_GROUP";
    public static final String CAN_UPDATE_GROUP = "CAN_UPDATE_GROUP";
    public static final String CAN_DELETE_GROUP = "CAN_DELETE_GROUP";

    // Task
    public static final String CAN_CREATE_TASK = "CAN_CREATE_TASK";
    public static final String CAN_READ_TASK = "CAN_READ_TASK";
    public static final String CAN_UPDATE_TASK = "CAN_UPDATE_TASK";
    public static final String CAN_DELETE_TASK = "CAN_DELETE_TASK";
    public static final String CAN_ASSIGN_TASK = "CAN_ASSIGN_TASK";
}
