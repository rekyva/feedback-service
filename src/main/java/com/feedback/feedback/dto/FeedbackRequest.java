package com.feedback.feedback.dto;

import com.feedback.feedback.enums.ContactType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;

@Getter
@Schema(description = "Request payload for submitting feedback")
public class FeedbackRequest {

    @Size(max = 100)
    @Schema(description = "Name of the person providing feedback", example = "Firstname Lastname")
    private String name;

    @Size(max = 100)
    @Email
    @Schema(description = "Email address of the submitter", example = "email@example.com")
    private String email;

    @NotNull
    @Schema(description = "Type of contact", example = "MARKETING", requiredMode = Schema.RequiredMode.REQUIRED)
    private ContactType contactType;

    @NotBlank
    @Size(max = 1000)
    @Schema(description = "Feedback message content", example = "Feedback content", requiredMode = Schema.RequiredMode.REQUIRED)
    private String message;
}
