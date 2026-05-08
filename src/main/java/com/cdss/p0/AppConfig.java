package com.cdss.p0;

import com.cdss.p1.AssessmentResult;
import com.cdss.p1.DepartmentProfile;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

/**
 * Teammate 1: App Bootstrap & Navigation
 */
public class AppConfig {
    public static String studentName = "Guest";
    public static Map<String, Integer> responses = new HashMap<>();
    public static Set<String> highPriorityDepts = new HashSet<>();
    public static Set<String> medPriorityDepts = new HashSet<>();
    public static Set<String> lowPriorityDepts = new HashSet<>();
    public static AssessmentResult lastResult;
    public static DepartmentProfile selectedDept;
    
    // UI Theme Constants
    public static final String ACCENT_COLOR = "#00d2ff";
    public static final String BG_COLOR = "#1a1a2e";
    public static final String CARD_BG = "#16213e";
}
