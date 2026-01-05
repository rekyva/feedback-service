package com.feedback.feedback.service;

import com.feedback.feedback.dto.FeedbackRequest;
import com.feedback.feedback.dto.FeedbackResponse;
import com.feedback.feedback.entity.Feedback;
import com.feedback.feedback.enums.ContactType;
import com.feedback.feedback.enums.SortDirection;
import com.feedback.feedback.mapper.FeedbackMapper;
import com.feedback.feedback.repository.FeedbackDSLRepository;
import com.feedback.feedback.repository.FeedbackRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class FeedbackServiceTest {

    @Mock
    private FeedbackRepository feedbackRepository;

    @Mock
    private FeedbackDSLRepository feedbackDSLRepository;

    @Mock
    private FeedbackMapper feedbackMapper;

    @InjectMocks
    private FeedbackService feedbackService;

    @Test
    void saveFeedback_happyPath(){
        FeedbackRequest request = new FeedbackRequest();
        Feedback feedback = new Feedback();
        Feedback savedFeedback = new Feedback();
        FeedbackResponse response = new FeedbackResponse();

        when(feedbackMapper.toEntity(request)).thenReturn(feedback);
        when(feedbackRepository.save(feedback)).thenReturn(savedFeedback);
        when(feedbackMapper.toDto(savedFeedback)).thenReturn(response);

        FeedbackResponse result = feedbackService.saveFeedback(request);
        assertThat(result).isEqualTo(response);
        verify(feedbackMapper).toEntity(request);
        verify(feedbackRepository).save(feedback);
        verify(feedbackMapper).toDto(savedFeedback);
    }

    @Test
    void getFeedbacks_happyPath(){
        ContactType contactType = ContactType.GENERAL;
        SortDirection sortDirection = SortDirection.ASC;
        Feedback feedback = new Feedback();
        FeedbackResponse response = new FeedbackResponse();

        when(feedbackDSLRepository.getFeedbacks(contactType,sortDirection)).thenReturn(List.of(feedback));
        when(feedbackMapper.toDto(feedback)).thenReturn(response);

        List<FeedbackResponse> result = feedbackService.getFeedbacks(contactType, sortDirection);

        assertThat(result).containsExactly(response);
        verify(feedbackDSLRepository).getFeedbacks(contactType, sortDirection);
        verify(feedbackMapper).toDto(feedback);
    }
}