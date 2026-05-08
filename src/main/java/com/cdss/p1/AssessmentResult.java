package com.cdss.p1;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.List;

public class AssessmentResult {
    private int id;
    private String studentName;
    private LocalDateTime timestamp;
    private Map<String, Double> scores; // Dept Title -> Percentage
    private List<DepartmentProfile> topMatches;
    private String explanation;
    private String strengths;
    private String improvements;

    public AssessmentResult(String studentName, LocalDateTime timestamp, Map<String, Double> scores, List<DepartmentProfile> topMatches) {
        this.studentName = studentName;
        this.timestamp = timestamp;
        this.scores = scores;
        this.topMatches = topMatches;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getStudentName() { return studentName; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public Map<String, Double> getScores() { return scores; }
    public List<DepartmentProfile> getTopMatches() { return topMatches; }
    public String getExplanation() { return explanation; }
    public void setExplanation(String explanation) { this.explanation = explanation; }
    public String getStrengths() { return strengths; }
    public void setStrengths(String strengths) { this.strengths = strengths; }
    public String getImprovements() { return improvements; }
    public void setImprovements(String improvements) { this.improvements = improvements; }
}
