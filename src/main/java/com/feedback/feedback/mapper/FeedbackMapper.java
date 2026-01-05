package com.feedback.feedback.mapper;

import com.feedback.feedback.dto.FeedbackRequest;
import com.feedback.feedback.dto.FeedbackResponse;
import com.feedback.feedback.entity.Feedback;
import org.springframework.stereotype.Component;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Component
public class FeedbackMapper {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter
            .ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZoneId.systemDefault());

    public FeedbackResponse toDto(Feedback feedback) {
        return FeedbackResponse.builder()
                .id(feedback.getId())
                .name(feedback.getName())
                .email(feedback.getEmail())
                .contactType(feedback.getContactType())
                .createdAt(feedback.getCreatedAt() != null
                        ? FORMATTER.format(feedback.getCreatedAt())
                        : null)
                .build();
    }

    public Feedback toEntity(FeedbackRequest request) {
        return Feedback.builder()
                .name(request.getName())
                .email(request.getEmail())
                .contactType(request.getContactType())
                .message(request.getMessage())
                .build();
    }
}
