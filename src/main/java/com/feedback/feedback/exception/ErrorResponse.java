package com.feedback.feedback.exception;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class ErrorResponse {

    @Schema(description = "HTTP status code", example = "400")
    private final int status;

    @Schema(description = "Error type", example = "InputValidationException")
    private final String error;

    @Schema(description = "Time error occurred", example = "2025-12-27T21:46:25")
    private final LocalDateTime timestamp;

    @Schema(description = "List of error messages", example = "[\"fieldName: must not be null\"]")
    private final List<String> messageList;
}
