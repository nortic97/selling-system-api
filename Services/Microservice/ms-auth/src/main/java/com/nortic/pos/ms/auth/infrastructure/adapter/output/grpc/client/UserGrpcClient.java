package com.nortic.pos.ms.auth.infrastructure.adapter.output.grpc.client;

import com.nortic.pos.es.user.grpc.UserServiceGrpc;
import com.nortic.pos.ms.auth.application.port.output.UserClient;
import com.nortic.pos.ms.auth.domain.model.LoginCredentials;
import com.nortic.pos.ms.auth.domain.model.RegisterRequest;
import com.nortic.pos.ms.auth.domain.model.User;
import com.nortic.pos.ms.auth.infrastructure.adapter.output.grpc.mapper.UserGrpcMapper;
import com.nortic.pos.ms.auth.infrastructure.adapter.output.grpc.exceptions.GrpcClientException;
import com.nortic.pos.ms.auth.infrastructure.adapter.output.grpc.utils.GrpcHeaders;
import io.grpc.StatusRuntimeException;
import io.grpc.stub.MetadataUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserGrpcClient implements UserClient {

    private final UserServiceGrpc.UserServiceBlockingStub userStub;
    private final GrpcHeaders grpcHeaders;
    private final UserGrpcMapper userGrpcMapper;

    @Override
    public User authenticate(LoginCredentials loginCredentials) {
        log.info("Authenticating user grpc: {}", loginCredentials.getUsername());

        var credentials = userGrpcMapper.toAuthenticateRequest(loginCredentials);
        try {
            var user = userStub
                    .withInterceptors(
                            MetadataUtils.newAttachHeadersInterceptor(grpcHeaders.generateHeaders())
                    )
                    .authenticate(credentials);
            log.info("Authenticate user grpc finalized...");
            return userGrpcMapper.toUser(user);
        } catch (StatusRuntimeException e) {
            String code = extractErrorCode(e);
            String message = extractErrorMessage(e);
            throw new GrpcClientException(code, message, e);
        }
    }

    @Override
    public User register(RegisterRequest registerRequest) {
        log.info("Registering user grpc: {}", registerRequest.getUsername());

        var request = userGrpcMapper.toCreateUserRequest(registerRequest);
        try {
            var user = userStub
                    .withInterceptors(
                            MetadataUtils.newAttachHeadersInterceptor(grpcHeaders.generateHeaders())
                    )
                    .createUser(request);
            log.info("Register user grpc finalized...");
            return userGrpcMapper.toUser(user);
        } catch (StatusRuntimeException e) {
            String code = extractErrorCode(e);
            String message = extractErrorMessage(e);
            throw new GrpcClientException(code, message, e);
        }
    }

    private String extractErrorCode(StatusRuntimeException e) {
        return e.getStatus().getCode().name();
    }

    private String extractErrorMessage(StatusRuntimeException e) {
        return e.getStatus().getDescription() != null ? e.getStatus().getDescription() : e.getMessage();
    }


}
