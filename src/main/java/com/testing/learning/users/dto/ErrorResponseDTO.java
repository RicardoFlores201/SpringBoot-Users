package com.testing.learning.users.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Setter
@Getter
public class ErrorResponseDTO {
    private int status;
    private String error;
    private String message;
    private String path;
}
