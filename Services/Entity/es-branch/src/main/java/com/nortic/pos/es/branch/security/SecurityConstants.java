package com.nortic.pos.es.branch.security;

import org.apache.tomcat.util.http.Method;

import java.util.List;

public final class SecurityConstants {

    private SecurityConstants() {
    }

    // API Routes
    public static final String API_BASE_PATH = "/api/v1/es/branch";

    public static final String BRANCH_ID = API_BASE_PATH + "/{id}";

    public static final String BRANCH_RESTORE = BRANCH_ID + "/restore";

    public static final String BRANCH_STATUS = BRANCH_ID + "/status";

    // Permissions (matching Permission.java format)
    public static final String PERMISSION_READ = "branch.read";
    public static final String PERMISSION_CREATE = "branch.create";
    public static final String PERMISSION_UPDATE = "branch.update";
    public static final String PERMISSION_DELETE = "branch.delete";
    public static final String PERMISSION_BRANCH_ALL = "branch.all";
    public static final String PERMISSION_SYSTEM_ALL = "system.all";

    // Allowed Methods
    public static final List<String> ALLOWED_METHODS = List.of(
            Method.GET,
            Method.POST,
            Method.PUT,
            Method.DELETE,
            Method.PATCH,
            Method.OPTIONS
    );

    // Allowed Headers
    public static  final List<String> ALLOWED_HEADERS = List.of(
            "Authorization",
            "Content-Type",
            "Correlation-Id",
            "Consumer-Id",
            "Store-Id"
    );

    // Allowed Origins
    public static final List<String> ALLOWED_ORIGINS = List.of(
            "http://localhost:4200",
            "http://localhost:8080",
            "http://localhost:8081"
    );

    // Public endpoints (no authentication required)
    public static final String[] PUBLIC_ENDPOINTS = {
            "/actuator/**",
            "/swagger-ui/**",
            "/v3/api-docs/**",
            "/swagger"
    };
}
