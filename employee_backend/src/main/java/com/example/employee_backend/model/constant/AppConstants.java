package com.example.ems.util;

public final class AppConstants {

    private AppConstants() {
        // Private constructor to prevent instantiation
    }

    // ============================
    // Roles
    // ============================
    public static final String ROLE_ADMIN = "ROLE_ADMIN";
    public static final String ROLE_USER = "ROLE_USER";

    // ============================
    // Default values
    // ============================
    public static final int DEFAULT_PAGE_NUMBER = 0;
    public static final int DEFAULT_PAGE_SIZE = 10;
    public static final String DEFAULT_SORT_BY = "id";
    public static final String DEFAULT_SORT_DIRECTION = "asc";

    // ============================
    // JWT
    // ============================
    public static final String JWT_HEADER = "Authorization";
    public static final String JWT_TOKEN_PREFIX = "Bearer ";

    // ============================
    // Messages
    // ============================
    public static final String MSG_RESOURCE_NOT_FOUND = "Resource not found with id: ";
    public static final String MSG_BAD_REQUEST = "Bad request: ";
    public static final String MSG_UNAUTHORIZED = "Unauthorized access";

}