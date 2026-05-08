package com.cdss.p3;

import com.cdss.p1.AssessmentResult;
import com.cdss.p1.DepartmentProfile;
import com.cdss.p1.Question;
import com.cdss.p2.Repository;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Teammate 4: Decision Logic / DSS Model
 * Advanced weighted sum model for University Department Selection.
 */
public class RecommendationEngine {
    private Repository repository;

    public RecommendationEngine(Repository repository) {
        this.repository = repository;
    }

    public AssessmentResult runDSS(String studentName, Map<String, Integer> responses, 
                                  Set<String> high, Set<String> med, Set<String> low) {
        List<DepartmentProfile> depts = repository.getAllDepartments();
        List<Question> questions = repository.getAllQuestions();

        // 1. Map user responses to technical competency scores (0.0 to 1.0)
        Map<String, Double> userTechnicalProfile = calculateTechnicalScores(questions, responses);

        // 2. Score each department
        Map<String, Double> finalScores = new HashMap<>();
        for (DepartmentProfile dept : depts) {
            double baseMatch = computeBaseMatch(dept, userTechnicalProfile);
            
            // 3. Apply Drag-and-Drop priority bonuses
            double priorityBonus = 0;
            if (high.contains(dept.getId())) priorityBonus = 15.0;
            else if (med.contains(dept.getId())) priorityBonus = 7.0;
            else if (low.contains(dept.getId())) priorityBonus = 2.0;
            
            double finalScore = Math.min(100.0, baseMatch + priorityBonus);
            finalScores.put(dept.getTitle(), finalScore);
        }

        // 4. Rank results
        List<DepartmentProfile> ranked = depts.stream()
                .sorted((d1, d2) -> finalScores.get(d2.getTitle()).compareTo(finalScores.get(d1.getTitle())))
                .collect(Collectors.toList());

        AssessmentResult result = new AssessmentResult(studentName, LocalDateTime.now(), finalScores, ranked.subList(0, 3));
        
        // 5. Build analytical feedback
        generateReportData(result, userTechnicalProfile);
        
        return result;
    }

    private Map<String, Double> calculateTechnicalScores(List<Question> questions, Map<String, Integer> responses) {
        Map<String, List<Integer>> categoryGroups = new HashMap<>();
        
        // Map questions to tech categories
        Map<String, String> qToTech = new HashMap<>();
        qToTech.put("Q1", "CODING"); qToTech.put("Q2", "CODING"); qToTech.put("Q8", "CODING");
        qToTech.put("Q3", "DATA"); qToTech.put("Q19", "DATA");
        qToTech.put("Q4", "SYSTEMS"); qToTech.put("Q16", "SYSTEMS");
        qToTech.put("Q5", "SECURITY"); qToTech.put("Q17", "SECURITY"); qToTech.put("Q24", "SECURITY");
        qToTech.put("Q6", "LOGIC"); qToTech.put("Q9", "LOGIC"); qToTech.put("Q15", "LOGIC");
        qToTech.put("Q7", "MATH"); qToTech.put("Q20", "MATH"); qToTech.put("Q23", "MATH");
        qToTech.put("Q13", "RESEARCH"); qToTech.put("Q10", "RESEARCH");
        qToTech.put("Q18", "CODING"); qToTech.put("Q21", "CODING");
        qToTech.put("Q22", "LOGIC");

        for (Question q : questions) {
            String techCat = qToTech.getOrDefault(q.getId(), "LOGIC");
            Integer val = responses.getOrDefault(q.getId(), 3);
            categoryGroups.computeIfAbsent(techCat, k -> new ArrayList<>()).add(val);
        }

        Map<String, Double> scores = new HashMap<>();
        categoryGroups.forEach((cat, values) -> {
            double avg = values.stream().mapToInt(Integer::intValue).average().orElse(3.0);
            scores.put(cat, (avg - 1) / 4.0); // Normalize to 0.0 - 1.0
        });
        return scores;
    }

    private double computeBaseMatch(DepartmentProfile dept, Map<String, Double> userProfile) {
        Map<String, Double> dw = dept.getCategoryWeights();
        double weightedSum = 0;
        double totalWeight = 0;

        for (Map.Entry<String, Double> entry : dw.entrySet()) {
            double userVal = userProfile.getOrDefault(entry.getKey(), 0.5);
            weightedSum += userVal * entry.getValue();
            totalWeight += entry.getValue();
        }

        return (weightedSum / totalWeight) * 85.0; // Base match is 85% of total max
    }

    private void generateReportData(AssessmentResult result, Map<String, Double> profile) {
        DepartmentProfile top = result.getTopMatches().get(0);
        
        StringBuilder strengths = new StringBuilder("Key Strengths: ");
        List<String> topTraits = profile.entrySet().stream()
                .filter(e -> e.getValue() > 0.7)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
        strengths.append(topTraits.isEmpty() ? "Balanced analytical profile" : String.join(", ", topTraits));
        result.setStrengths(strengths.toString());

        result.setExplanation("The DSS identifies a strong correlation between your " + 
                (topTraits.isEmpty() ? "general technical aptitude" : topTraits.get(0).toLowerCase() + " focus") +
                " and the curriculum of " + top.getTitle() + ".");
        
        result.setImprovements("To excel in this path, focus on mastering: " + top.getCoreSkills());
    }
}
