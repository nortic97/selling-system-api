package com.nortic.pos.ms.auth.infrastructure.adapter.input.grpc.mapper;

import com.nortic.pos.ms.auth.domain.model.AuthResponse;
import com.nortic.pos.ms.auth.domain.model.LoginCredentials;
import com.nortic.pos.ms.auth.domain.model.TokenExchange;
import com.nortic.pos.ms.auth.grpc.AuthProto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public abstract class AuthGrpcMapper {

    @Mapping(target = "storeId", ignore = true)
    @Mapping(target = "accessTypeEnum", source = "accessType")
    public abstract LoginCredentials toLoginCredentials(AuthProto.LoginRequest loginRequest);

    @Mapping(target = "accessTypeEnum", source = "accessType")
    public abstract LoginCredentials toLoginCredentials(AuthProto.EmployeeLoginRequest loginRequest);

    @Mapping(target = "tokenType", source = "tokenTypeEnum")
    @Mapping(target = "unknownFields", ignore = true)
    @Mapping(target = "tokenTypeBytes", ignore = true)
    @Mapping(target = "tokenBytes", ignore = true)
    @Mapping(target = "refreshTokenBytes", ignore = true)
    @Mapping(target = "mergeUnknownFields", ignore = true)
    @Mapping(target = "mergeFrom", ignore = true)
    @Mapping(target = "clearOneof", ignore = true)
    @Mapping(target = "clearField", ignore = true)
    @Mapping(target = "allFields", ignore = true)
    public abstract AuthProto.LoginResponse toLoginResponse(AuthResponse authResponse);

    public abstract TokenExchange toTokenExchange(AuthProto.TokenExchangeRequest tokenExchangeRequest);
}
