package com.cdss.p1;

import java.util.Map;

/**
 * Teammate 2: Model & Entities
 */
public class DepartmentProfile {
    private String id;
    private String title;
    private String description;
    private String suitableStudent;
    private String coreSkills;
    private String careerPaths;
    private String subjects;
    
    // Ideal weights for DSS calculation
    // Categories: CODING, MATH, LOGIC, CREATIVITY, SYSTEMS, DATA
    private Map<String, Double> categoryWeights;

    public DepartmentProfile(String id, String title, String description, String suitableStudent, 
                             String coreSkills, String careerPaths, String subjects, Map<String, Double> categoryWeights) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.suitableStudent = suitableStudent;
        this.coreSkills = coreSkills;
        this.careerPaths = careerPaths;
        this.subjects = subjects;
        this.categoryWeights = categoryWeights;
    }

    // Getters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getSuitableStudent() { return suitableStudent; }
    public String getCoreSkills() { return coreSkills; }
    public String getCareerPaths() { return careerPaths; }
    public String getSubjects() { return subjects; }
    public Map<String, Double> getCategoryWeights() { return categoryWeights; }
}
