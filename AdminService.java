package com.healthcare.service;

import com.healthcare.dto.DTOs.*;
import com.healthcare.model.DiagnosisRecord;
import com.healthcare.model.MedicalTip;
import com.healthcare.repository.*;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class AdminService {

    @Autowired private UserRepository userRepository;
    @Autowired private DiagnosisRecordRepository diagnosisRecordRepository;
    @Autowired private FeedbackRepository feedbackRepository;
    @Autowired private MedicalTipRepository medicalTipRepository;

    public DashboardStats getStats() {
        DashboardStats stats = new DashboardStats();

        stats.setTotalUsers(userRepository.count());
        stats.setTotalDiagnoses(diagnosisRecordRepository.count());

        List<DiagnosisRecord> all = diagnosisRecordRepository.findAll();

        stats.setCriticalCases(all.stream()
            .filter(r -> r.getSeverityLevel() == DiagnosisRecord.SeverityLevel.CRITICAL).count());
        stats.setHighSeverityCases(all.stream()
            .filter(r -> r.getSeverityLevel() == DiagnosisRecord.SeverityLevel.HIGH).count());

        // Severity breakdown
        Map<String, Long> bySeverity = new LinkedHashMap<>();
        bySeverity.put("LOW",      all.stream().filter(r -> r.getSeverityLevel() == DiagnosisRecord.SeverityLevel.LOW).count());
        bySeverity.put("MEDIUM",   all.stream().filter(r -> r.getSeverityLevel() == DiagnosisRecord.SeverityLevel.MEDIUM).count());
        bySeverity.put("HIGH",     stats.getHighSeverityCases());
        bySeverity.put("CRITICAL", stats.getCriticalCases());
        stats.setDiagnosisBySeverity(bySeverity);

        // Average feedback rating
        stats.setAverageFeedbackRating(feedbackRepository.averageRating());
        stats.setAccuratePredictions(feedbackRepository.countByWasAccurateTrue());
        stats.setInaccuratePredictions(feedbackRepository.countByWasAccurateFalse());

        // Top diseases
        Map<String, Long> diseaseCount = new HashMap<>();
        for (DiagnosisRecord r : all) {
            if (r.getPredictedDiseases() != null) {
                String[] diseases = r.getPredictedDiseases().split(",");
                if (diseases.length > 0) {
                    String top = diseases[0].trim();
                    diseaseCount.merge(top, 1L, Long::sum);
                }
            }
        }
        List<TopDiseaseEntry> topDiseases = diseaseCount.entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
            .limit(8)
            .map(e -> new TopDiseaseEntry(e.getKey(), e.getValue()))
            .collect(Collectors.toList());
        stats.setTopDiseases(topDiseases);

        // Recent diagnoses (last 10)
        List<RecentDiagnosis> recent = all.stream()
            .sorted(Comparator.comparing(DiagnosisRecord::getDiagnosedAt).reversed())
            .limit(10)
            .map(r -> new RecentDiagnosis(
                r.getId(),
                r.getSymptomsEntered(),
                r.getPredictedDiseases(),
                r.getSeverityLevel() != null ? r.getSeverityLevel().name() : "LOW",
                r.getDiagnosedAt()
            ))
            .collect(Collectors.toList());
        stats.setRecentDiagnoses(recent);

        return stats;
    }

    public List<MedicalTipResponse> getAllTips() {
        return medicalTipRepository.findAll().stream()
            .map(MedicalTipResponse::from)
            .collect(Collectors.toList());
    }

    public List<MedicalTipResponse> getTipsByCategory(String category) {
        return medicalTipRepository.findByCategory(category.toUpperCase()).stream()
            .map(MedicalTipResponse::from)
            .collect(Collectors.toList());
    }

    @PostConstruct
    public void seedTips() {
        if (medicalTipRepository.count() > 0) return;

        List<MedicalTip> tips = Arrays.asList(
            tip("Drink Enough Water", "Adults need 2–3 liters of water daily. Staying well-hydrated helps kidneys function properly, maintains skin health, regulates body temperature, and prevents kidney stones. Keep a water bottle nearby as a reminder.", "NUTRITION", "💧"),
            tip("Get 7-9 Hours of Sleep", "Quality sleep is essential for cellular repair, immune function, memory consolidation, and hormonal balance. Maintain a consistent sleep schedule, avoid screens 1 hour before bed, and keep your room cool and dark.", "PREVENTION", "😴"),
            tip("30 Minutes of Exercise Daily", "Regular moderate exercise (brisk walking, cycling, swimming) reduces risk of heart disease, type 2 diabetes, depression, and certain cancers. Even 10-minute bursts throughout the day are beneficial.", "EXERCISE", "🏃"),
            tip("Wash Hands Properly", "Wash hands with soap for at least 20 seconds before eating, after using the toilet, after coughing/sneezing. Proper hand hygiene prevents 80% of common infections including colds, flu, and gastrointestinal illnesses.", "HYGIENE", "🧼"),
            tip("Eat More Fruits and Vegetables", "Aim for 5 servings of fruits and vegetables daily. They provide essential vitamins, minerals, fiber, and antioxidants that protect against chronic diseases. Choose a variety of colors for maximum nutritional benefit.", "NUTRITION", "🥦"),
            tip("Manage Stress Actively", "Chronic stress weakens the immune system and increases risk of heart disease, depression, and metabolic disorders. Practice deep breathing, meditation, yoga, or progressive muscle relaxation for 10–15 minutes daily.", "MENTAL_HEALTH", "🧘"),
            tip("Schedule Regular Checkups", "Annual health screenings detect conditions like hypertension, diabetes, high cholesterol, and cancer at early, treatable stages. Don't wait for symptoms — preventive care saves lives.", "PREVENTION", "🏥"),
            tip("Limit Ultra-Processed Foods", "Reduce consumption of chips, sugary drinks, fast food, and packaged snacks. These are high in sodium, sugar, and unhealthy fats. Cook at home using whole ingredients when possible.", "NUTRITION", "🥗"),
            tip("Practice Good Posture", "Poor posture leads to back pain, neck strain, and reduced lung capacity. When sitting, keep feet flat on the floor, screen at eye level, and take a 5-minute standing break every hour.", "EXERCISE", "🪑"),
            tip("Protect Your Mental Health", "Mental health is as important as physical health. Talk to trusted people about your feelings, set realistic goals, practice gratitude daily, limit social media use, and seek professional help without stigma when needed.", "MENTAL_HEALTH", "🧠"),
            tip("Don't Skip Breakfast", "A nutritious breakfast with protein and fiber stabilizes blood sugar, improves concentration, reduces overeating later in the day. Include eggs, whole grains, nuts, or yogurt.", "NUTRITION", "🍳"),
            tip("Sanitize High-Touch Surfaces", "Doorknobs, phones, keyboards, and light switches harbor bacteria and viruses. Clean these surfaces with disinfectant wipes regularly, especially during cold/flu season.", "HYGIENE", "🧹"),
            tip("Limit Alcohol Consumption", "Excessive alcohol damages the liver, heart, and brain; increases cancer risk; disrupts sleep; and worsens mental health conditions. Limit to no more than 1 drink/day for women and 2/day for men.", "PREVENTION", "🚫"),
            tip("Quit Smoking", "Smoking is the leading preventable cause of death, responsible for lung cancer, COPD, heart disease, and stroke. Within 20 minutes of quitting, your blood pressure begins to drop. Resources: call a quit line or use NRT patches.", "PREVENTION", "🚭"),
            tip("Protect Your Eyes", "Take a 20-20-20 break: every 20 minutes, look at something 20 feet away for 20 seconds. Use blue-light filtering glasses if working long hours on screens. Get annual eye exams.", "PREVENTION", "👁️")
        );
        medicalTipRepository.saveAll(tips);
    }

    private MedicalTip tip(String title, String content, String category, String icon) {
        MedicalTip t = new MedicalTip();
        t.setTitle(title);
        t.setContent(content);
        t.setCategory(category);
        t.setIcon(icon);
        return t;
    }
}
