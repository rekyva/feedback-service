package com.feedback.feedback.dto;

import com.feedback.feedback.enums.ContactType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Schema(description = "Representation of feedback details")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackResponse {

    @Schema(description = "Unique identifier of the feedback", example = "123")
    private Long id;

    @Schema(description = "Name of the person providing feedback", example = "Firstname Lastname")
    private String name;

    @Schema(description = "Email address of the submitter", example = "email@example.com")
    private String email;

    @Schema(description = "Type of contact", example = "MARKETING")
    private ContactType contactType;

    @Schema(description = "Feedback message content", example = "Feedback content")
    private String message;

    @Schema(description = "Date and time (UTC) when the feedback was submitted", example = "2025-12-26 21:15:30")
    private String createdAt;
}
