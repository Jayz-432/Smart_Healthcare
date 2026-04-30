package com.healthcare.service;

import com.healthcare.dto.DTOs.*;
import com.healthcare.model.DiagnosisRecord;
import com.healthcare.model.Feedback;
import com.healthcare.repository.DiagnosisRecordRepository;
import com.healthcare.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FeedbackService {

    @Autowired private FeedbackRepository feedbackRepository;
    @Autowired private DiagnosisRecordRepository diagnosisRecordRepository;

    public FeedbackResponse submitFeedback(FeedbackRequest request) {
        if (request.getRating() == null || request.getRating() < 1 || request.getRating() > 5)
            throw new IllegalArgumentException("Rating must be between 1 and 5");

        Feedback feedback = new Feedback();
        feedback.setRating(request.getRating());
        feedback.setComment(request.getComment());
        feedback.setWasAccurate(request.getWasAccurate());

        if (request.getDiagnosisRecordId() != null) {
            diagnosisRecordRepository.findById(request.getDiagnosisRecordId())
                .ifPresent(feedback::setDiagnosisRecord);
        }

        return FeedbackResponse.from(feedbackRepository.save(feedback));
    }
}
