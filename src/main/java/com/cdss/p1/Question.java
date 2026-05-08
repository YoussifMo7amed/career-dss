package com.cdss.p1;

public class Question {
    private String id;
    private String text;
    private String category; // CODING, MATH, LOGIC, CREATIVITY, SYSTEMS, DATA, SECURITY
    private String scenario; // Optional scenario text

    public Question(String id, String text, String category, String scenario) {
        this.id = id;
        this.text = text;
        this.category = category;
        this.scenario = scenario;
    }

    public String getId() { return id; }
    public String getText() { return text; }
    public String getCategory() { return category; }
    public String getScenario() { return scenario; }
}
