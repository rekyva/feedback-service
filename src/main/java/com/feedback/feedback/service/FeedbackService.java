package com.feedback.feedback.service;

import com.feedback.feedback.dto.FeedbackRequest;
import com.feedback.feedback.dto.FeedbackResponse;
import com.feedback.feedback.entity.Feedback;
import com.feedback.feedback.enums.ContactType;
import com.feedback.feedback.enums.SortDirection;
import com.feedback.feedback.mapper.FeedbackMapper;
import com.feedback.feedback.repository.FeedbackDSLRepository;
import com.feedback.feedback.repository.FeedbackRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;
    private final FeedbackDSLRepository feedbackDSLRepository;
    private final FeedbackMapper feedbackMapper;


    @Transactional(readOnly = true)
    public List<FeedbackResponse> getFeedbacks(ContactType contactType, SortDirection sortDirection) {
        List<Feedback> feedbacks = feedbackDSLRepository.getFeedbacks(contactType, sortDirection);
        return feedbacks.stream()
                .map(feedbackMapper::toDto)
                .toList();
    }

    @Transactional
    public FeedbackResponse saveFeedback(FeedbackRequest request) {
        Feedback feedback = feedbackMapper.toEntity(request);
        Feedback savedFeedback = feedbackRepository.save(feedback);
        return feedbackMapper.toDto(savedFeedback);
    }

}
