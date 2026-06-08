package com.example.libms_email.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EmailRequestDto {

    @NotBlank(message = "email is mandatory")
    private String toEmail;

    @NotBlank(message = "message is mandatory")
    private String message;

    @NotNull(message = "borrowerId is mandatory")
    private Long borrowingId;

    @NotNull(message = "bookId is mandatory")
    private Long bookId;

    @NotNull(message = "borrowerId is mandatory")
    private Long borrowerId;

}
