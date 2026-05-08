package com.cdss.p1;

import java.util.Map;

public class CareerProfile {
    private String id;
    private String title;
    private String description;
    private String requiredSkills;
    private String personalityFit;
    private String typicalTasks;
    
    // Ideal Weights for matching
    private Map<String, Double> idealWeights;

    public CareerProfile(String id, String title, String description, String requiredSkills, 
                         String personalityFit, String typicalTasks, Map<String, Double> idealWeights) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.requiredSkills = requiredSkills;
        this.personalityFit = personalityFit;
        this.typicalTasks = typicalTasks;
        this.idealWeights = idealWeights;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getRequiredSkills() { return requiredSkills; }
    public String getPersonalityFit() { return personalityFit; }
    public String getTypicalTasks() { return typicalTasks; }
    public Map<String, Double> getIdealWeights() { return idealWeights; }
}
