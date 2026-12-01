package com.nortic.pos.ms.auth.infrastructure.adapter.input.rest.dto;


import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.util.http.Method;

import java.util.List;

@Getter
@RequiredArgsConstructor
public enum CorsConfigEnum {

    ALLOWED_ORIGINS(List.of(
            "http://localhost:4200")),
    ALLOWED_METHODS(List.of(
            Method.GET,
            Method.POST,
            Method.PUT,
            Method.DELETE,
            Method.PATCH,
            Method.OPTIONS
    )),
    ALLOWED_HEADERS(List.of(
            "Authorization",
            "Content-Type",
            "Correlation-Id",
            "Consumer-Id"
    ));

    private final List<String> list;


}
