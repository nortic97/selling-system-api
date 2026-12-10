package com.nortic.pos.ms.auth.infrastructure.adapter.output.grpc.client;

import com.nortic.pos.es.role.grpc.RoleServiceGrpc;
import com.nortic.pos.ms.auth.application.port.output.RoleClient;
import com.nortic.pos.ms.auth.domain.model.Permission;
import com.nortic.pos.ms.auth.infrastructure.adapter.output.grpc.mapper.RoleGrpcMapper;
import com.nortic.pos.ms.auth.infrastructure.adapter.output.grpc.exceptions.GrpcClientException;
import com.nortic.pos.ms.auth.infrastructure.adapter.output.grpc.utils.GrpcHeaders;
import io.grpc.StatusRuntimeException;
import io.grpc.stub.MetadataUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class RoleGrpcClient implements RoleClient {

    private final RoleServiceGrpc.RoleServiceBlockingStub roleStub;
    private final GrpcHeaders grpcHeaders;
    private final RoleGrpcMapper roleGrpcMapper;

    @Override
    public List<Permission> getRolePermission(UUID roleId) {
        log.info("Get role permissions by ID {}", roleId);
        try {
            var permissions = roleStub.withInterceptors(
                    MetadataUtils.newAttachHeadersInterceptor(grpcHeaders.generateHeaders())
            ).getRolePermission(roleGrpcMapper.toPermissionIdRequest(roleId));
            log.info("Get role permissions by ID: {} Finalized...",roleId);
            return roleGrpcMapper.toPermissionResponseDTO(permissions);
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
