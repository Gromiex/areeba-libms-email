package com.example.libms_email.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EmailRequestDto {

    @NotBlank(message = "email is mandatory")
    private String email;

    @NotBlank(message = "message is mandatory")
    private String message;
}
