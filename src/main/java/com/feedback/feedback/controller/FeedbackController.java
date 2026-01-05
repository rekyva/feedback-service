package com.feedback.feedback.controller;

import com.feedback.feedback.annotation.DefaultErrorResponses;
import com.feedback.feedback.dto.FeedbackRequest;
import com.feedback.feedback.dto.FeedbackResponse;
import com.feedback.feedback.enums.ContactType;
import com.feedback.feedback.enums.SortDirection;
import com.feedback.feedback.service.FeedbackService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/feedbacks")
@DefaultErrorResponses
@RequiredArgsConstructor
public class FeedbackController {

    private final FeedbackService feedbackService;

    @Operation(summary = "Get list of feedbacks")
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<List<FeedbackResponse>> getFeedbacks(@RequestParam(required = false) ContactType contactType,
                                                               @RequestParam(defaultValue = "ASC", required = false) SortDirection sortDirection) {
        List<FeedbackResponse> feedbacks = feedbackService.getFeedbacks(contactType, sortDirection);
        return ResponseEntity.ok(feedbacks);

    }

    @Operation(summary = "Save feedback")
    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<FeedbackResponse> saveFeedback(@Valid @RequestBody FeedbackRequest request) {
        FeedbackResponse response = feedbackService.saveFeedback(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

}
