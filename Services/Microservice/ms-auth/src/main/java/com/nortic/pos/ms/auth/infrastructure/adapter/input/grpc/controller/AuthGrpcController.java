package com.nortic.pos.ms.auth.infrastructure.adapter.input.grpc.controller;

import com.google.protobuf.Empty;
import com.nortic.pos.ms.auth.application.port.input.LoginUseCase;
import com.nortic.pos.ms.auth.application.port.output.TokenProvider;
import com.nortic.pos.ms.auth.domain.model.enums.TokenTypeEnum;
import com.nortic.pos.ms.auth.grpc.AuthProto;
import com.nortic.pos.ms.auth.grpc.AuthServiceGrpc;
import com.nortic.pos.ms.auth.infrastructure.adapter.input.grpc.mapper.AuthGrpcMapper;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.grpc.server.service.GrpcService;

@Slf4j
@GrpcService
@RequiredArgsConstructor
public class AuthGrpcController extends AuthServiceGrpc.AuthServiceImplBase {

    private final LoginUseCase loginUseCase;
    private final TokenProvider tokenProvider;
    private final AuthGrpcMapper authGrpcMapper;

    @Override
    public void login(AuthProto.LoginRequest request, StreamObserver<AuthProto.LoginResponse> responseObserver) {
        log.info("Login Grpc Controller");
        var loginCredentials = authGrpcMapper.toLoginCredentials(request);
        var authResponse = loginUseCase.loginUser(loginCredentials);
        var responseToken = authGrpcMapper.toLoginResponse(authResponse);
        responseObserver.onNext(responseToken);
        responseObserver.onCompleted();
        log.info("Login Grpc Controller Finalized");
    }

    @Override
    public void loginEmployee(AuthProto.EmployeeLoginRequest request, StreamObserver<AuthProto.LoginResponse> responseObserver) {
        log.info("Login Employee Grpc Controller");
        var loginCredentials = authGrpcMapper.toLoginCredentials(request);
        var authResponse = loginUseCase.loginEmployee(loginCredentials);
        var responseToken = authGrpcMapper.toLoginResponse(authResponse);
        responseObserver.onNext(responseToken);
        responseObserver.onCompleted();
        log.info("Login Employee Controller Finalized");
    }

    @Override
    public void tokenExchange(AuthProto.TokenExchangeRequest request, StreamObserver<AuthProto.LoginResponse> responseObserver) {
        log.info("Token Exchange Grpc Controller");
        var exchange = authGrpcMapper.toTokenExchange(request);
        var tokenExchange = loginUseCase.tokenExchange(exchange);
        var responseToken = authGrpcMapper.toLoginResponse(tokenExchange);
        responseObserver.onNext(responseToken);
        responseObserver.onCompleted();
        log.info("Token Exchange Controller Finalized");
    }

    @Override
    public void generateInternalToken(Empty request, StreamObserver<AuthProto.LoginResponse> responseObserver) {
        log.info("Generate Internal Token Grpc Controller");
        var token = tokenProvider.generateInternalJwt();
        var responseToken = AuthProto.LoginResponse.newBuilder()
                .setToken(token)
                .setRefreshToken("")
                .setTokenType(TokenTypeEnum.BEARER.getValue())
                .build();
        responseObserver.onNext(responseToken);
        responseObserver.onCompleted();
        log.info("Generate Internal Token Grpc Controller Finalized");
    }

    @Override
    public void register(AuthProto.RegisterRequest request, StreamObserver<AuthProto.UserResponse> responseObserver) {
        log.info("Register Grpc Controller");
        var registerRequest = authGrpcMapper.toRegisterRequest(request);
        var user = loginUseCase.register(registerRequest);
        var userResponse = authGrpcMapper.toUserResponse(user);
        responseObserver.onNext(userResponse);
        responseObserver.onCompleted();
        log.info("Register Grpc Controller Finalized");
    }
}
