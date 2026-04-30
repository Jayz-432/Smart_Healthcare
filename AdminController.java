package com.healthcare.controller;

import com.healthcare.dto.DTOs.*;
import com.healthcare.service.AdminService;
import com.healthcare.service.DiagnosisService;
import com.healthcare.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired private AdminService adminService;
    @Autowired private DiagnosisService diagnosisService;
    @Autowired private FeedbackService feedbackService;

    /** Dashboard statistics */
    @GetMapping("/stats")
    public ResponseEntity<ApiResponse<DashboardStats>> getStats() {
        return ResponseEntity.ok(ApiResponse.success(adminService.getStats(), "Stats retrieved"));
    }

    /** All health tips */
    @GetMapping("/tips")
    public ResponseEntity<ApiResponse<List<MedicalTipResponse>>> getTips(
            @RequestParam(required = false) String category) {
        List<MedicalTipResponse> tips = category != null
            ? adminService.getTipsByCategory(category)
            : adminService.getAllTips();
        return ResponseEntity.ok(ApiResponse.success(tips, "Tips retrieved"));
    }

    /** All diseases from knowledge base */
    @GetMapping("/diseases")
    public ResponseEntity<ApiResponse<List<DiseaseInfoResponse>>> getDiseases() {
        return ResponseEntity.ok(ApiResponse.success(diagnosisService.getAllDiseases(), "Diseases retrieved"));
    }

    /** Submit feedback */
    @PostMapping("/feedback")
    public ResponseEntity<ApiResponse<FeedbackResponse>> submitFeedback(@RequestBody FeedbackRequest request) {
        try {
            FeedbackResponse fb = feedbackService.submitFeedback(request);
            return ResponseEntity.ok(ApiResponse.success(fb, "Feedback submitted"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error(e.getMessage()));
        }
    }
}
