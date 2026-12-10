package com.nortic.pos.ms.auth.infrastructure.adapter.input.grpc.mapper;

import com.google.protobuf.Timestamp;
import com.nortic.pos.ms.auth.domain.model.AuthResponse;
import com.nortic.pos.ms.auth.domain.model.LoginCredentials;
import com.nortic.pos.ms.auth.domain.model.RegisterRequest;
import com.nortic.pos.ms.auth.domain.model.TokenExchange;
import com.nortic.pos.ms.auth.domain.model.User;
import com.nortic.pos.ms.auth.grpc.AuthProto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.time.Instant;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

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

    public abstract RegisterRequest toRegisterRequest(AuthProto.RegisterRequest registerRequest);

    @Mapping(target = "usernameBytes", ignore = true)
    @Mapping(target = "photoUrlBytes", ignore = true)
    @Mapping(target = "phoneBytes", ignore = true)
    @Mapping(target = "passwordBytes", ignore = true)
    @Mapping(target = "mergeUpdatedAt", ignore = true)
    @Mapping(target = "mergeCreatedAt", ignore = true)
    @Mapping(target = "lastNameBytes", ignore = true)
    @Mapping(target = "idBytes", ignore = true)
    @Mapping(target = "firstNameBytes", ignore = true)
    @Mapping(target = "emailBytes", ignore = true)
    @Mapping(target = "documentTypeBytes", ignore = true)
    @Mapping(target = "documentNumberBytes", ignore = true)
    @Mapping(target = "dateOfBirthBytes", ignore = true)
    @Mapping(target = "addressBytes", ignore = true)
    @Mapping(target = "unknownFields", ignore = true)
    @Mapping(target = "mergeUnknownFields", ignore = true)
    @Mapping(target = "mergeFrom", ignore = true)
    @Mapping(target = "clearOneof", ignore = true)
    @Mapping(target = "clearField", ignore = true)
    @Mapping(target = "allFields", ignore = true)
    public abstract AuthProto.UserResponse toUserResponse(User user);

    protected LocalDate map(String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        return LocalDate.parse(value);
    }

    protected Timestamp map(OffsetDateTime value) {
        if (value == null) {
            return null;
        }
        Instant instant = value.toInstant();
        return Timestamp.newBuilder()
                .setSeconds(instant.getEpochSecond())
                .setNanos(instant.getNano())
                .build();
    }
}
