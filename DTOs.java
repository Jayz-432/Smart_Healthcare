package com.healthcare.dto;

import com.healthcare.model.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class DTOs {

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class UserRegistrationRequest {
        private String fullName;
        private String email;
        private Integer age;
        private String gender;
        private String bloodGroup;
        private String knownAllergies;
        private String existingConditions;
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class UserResponse {
        private Long id;
        private String fullName;
        private String email;
        private Integer age;
        private String gender;
        private String bloodGroup;
        private String knownAllergies;
        private String existingConditions;
        private LocalDateTime createdAt;
        private int totalDiagnoses;

        public static UserResponse from(User user) {
            UserResponse r = new UserResponse();
            r.setId(user.getId());
            r.setFullName(user.getFullName());
            r.setEmail(user.getEmail());
            r.setAge(user.getAge());
            r.setGender(user.getGender().name());
            r.setBloodGroup(user.getBloodGroup());
            r.setKnownAllergies(user.getKnownAllergies());
            r.setExistingConditions(user.getExistingConditions());
            r.setCreatedAt(user.getCreatedAt());
            r.setTotalDiagnoses(user.getDiagnosisHistory() != null ? user.getDiagnosisHistory().size() : 0);
            return r;
        }
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class SymptomRequest {
        private List<String> symptoms;
        private Long userId;
        private String sessionId;
        private Integer age;
        private String gender;
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class DiseaseResult {
        private String diseaseName;
        private int matchScore;
        private double confidence;
        private String description;
        private List<String> matchedSymptoms;
        private List<String> precautions;
        private List<String> recommendations;
        private String severityLevel;
        private String specialistToVisit;
        private boolean emergencyWarning;
        private String bodySystem;
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class DiagnosisResponse {
        private List<DiseaseResult> predictions;
        private List<String> generalAdvice;
        private String overallSeverity;
        private boolean seekImmediateCare;
        private String disclaimer;
        private Long recordId;
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class DiagnosisHistoryItem {
        private Long id;
        private String symptomsEntered;
        private String predictedDiseases;
        private String severityLevel;
        private LocalDateTime diagnosedAt;
        private String precautions;

        public static DiagnosisHistoryItem from(DiagnosisRecord r) {
            DiagnosisHistoryItem item = new DiagnosisHistoryItem();
            item.setId(r.getId());
            item.setSymptomsEntered(r.getSymptomsEntered());
            item.setPredictedDiseases(r.getPredictedDiseases());
            item.setSeverityLevel(r.getSeverityLevel() != null ? r.getSeverityLevel().name() : "LOW");
            item.setDiagnosedAt(r.getDiagnosedAt());
            item.setPrecautions(r.getPrecautions());
            return item;
        }
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class FeedbackRequest {
        private Long diagnosisRecordId;
        private Integer rating;
        private String comment;
        private Boolean wasAccurate;
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class FeedbackResponse {
        private Long id;
        private Integer rating;
        private String comment;
        private Boolean wasAccurate;
        private LocalDateTime submittedAt;

        public static FeedbackResponse from(Feedback f) {
            FeedbackResponse r = new FeedbackResponse();
            r.setId(f.getId());
            r.setRating(f.getRating());
            r.setComment(f.getComment());
            r.setWasAccurate(f.getWasAccurate());
            r.setSubmittedAt(f.getSubmittedAt());
            return r;
        }
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class DashboardStats {
        private long totalUsers;
        private long totalDiagnoses;
        private long criticalCases;
        private long highSeverityCases;
        private Double averageFeedbackRating;
        private long accuratePredictions;
        private long inaccuratePredictions;
        private Map<String, Long> diagnosisBySeverity;
        private List<TopDiseaseEntry> topDiseases;
        private List<RecentDiagnosis> recentDiagnoses;
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class TopDiseaseEntry {
        private String diseaseName;
        private long count;
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class RecentDiagnosis {
        private Long id;
        private String symptoms;
        private String diseases;
        private String severity;
        private LocalDateTime diagnosedAt;
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class MedicalTipResponse {
        private Long id;
        private String title;
        private String content;
        private String category;
        private String icon;

        public static MedicalTipResponse from(MedicalTip t) {
            MedicalTipResponse r = new MedicalTipResponse();
            r.setId(t.getId());
            r.setTitle(t.getTitle());
            r.setContent(t.getContent());
            r.setCategory(t.getCategory());
            r.setIcon(t.getIcon());
            return r;
        }
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class DiseaseInfoResponse {
        private String name;
        private String description;
        private List<String> symptoms;
        private List<String> precautions;
        private List<String> recommendations;
        private String severity;
        private String specialist;
        private boolean emergency;
        private String bodySystem;
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class ApiResponse<T> {
        private boolean success;
        private String message;
        private T data;

        public static <T> ApiResponse<T> success(T data, String message) {
            return new ApiResponse<>(true, message, data);
        }

        public static <T> ApiResponse<T> error(String message) {
            return new ApiResponse<>(false, message, null);
        }
    }
}
