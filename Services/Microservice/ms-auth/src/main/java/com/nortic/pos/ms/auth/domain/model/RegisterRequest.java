package com.nortic.pos.ms.auth.domain.model;

import com.nortic.pos.ms.auth.domain.model.enums.DocumentTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
    private String firstName;
    private String lastName;
    private DocumentTypeEnum documentType;
    private String documentNumber;
    private String username;
    private String password;
    private String email;
    private String phone;
    private String address;
    private LocalDate dateOfBirth;
    private String photoUrl;
}
