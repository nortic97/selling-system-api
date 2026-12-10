package com.nortic.pos.ms.auth.infrastructure.adapter.output.grpc.exceptions;

import lombok.Getter;

@Getter
public class GrpcClientException extends RuntimeException {
    private final String code;

    public GrpcClientException(String code, String message) {
        super(message);
        this.code = code;
    }

    public GrpcClientException(String code, String message, Throwable cause) {
        super(message, cause);
        this.code = code;
    }

}
