
package com.nortic.pos.ms.auth.infrastructure.adapter.input.grpc.exception;

import com.nortic.pos.ms.auth.infrastructure.adapter.output.grpc.exceptions.GrpcClientException;
import io.grpc.Status;
import lombok.extern.slf4j.Slf4j;
import org.springframework.grpc.server.advice.GrpcAdvice;
import org.springframework.grpc.server.advice.GrpcExceptionHandler;

@Slf4j
@GrpcAdvice
public class GrpcException {

    @GrpcExceptionHandler(GrpcClientException.class)
    public Status handleGrpcClientException(GrpcClientException ex) {
        log.error("gRPC client error: code={}, message={}",
                ex.getCode(), ex.getMessage(), ex);

        return Status.INTERNAL
                .withDescription(ex.getMessage())
                .withCause(ex);
    }

    @GrpcExceptionHandler(Exception.class)
    public Status handleGenericException(Exception ex) {
        log.error("Unexpected error occurred in gRPC service", ex);

        return Status.INTERNAL
                .withDescription("An unexpected error occurred")
                .withCause(ex);
    }
}
