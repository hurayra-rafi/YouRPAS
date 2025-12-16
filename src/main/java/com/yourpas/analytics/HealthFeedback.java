package com.yourpas.analytics;

public class HealthFeedback {

    public static String getFeedback(double score) {

        if (score < 60) {
            return "⚠ ACADEMIC RISK\n\n"
                 + "Your performance is below satisfactory.\n"
                 + "Faculty guidance is strongly recommended.";
        }
        else if (score < 80) {
            return "⚠ MODERATE PERFORMANCE\n\n"
                 + "Try improving consistency and regular study habits.";
        }
        else {
            return "✅ EXCELLENT PERFORMANCE\n\n"
                 + "Keep maintaining your current academic momentum!";
        }
    }

    public static String getColorTag(double score) {
        if (score < 60) return "RED";
        if (score < 80) return "ORANGE";
        return "GREEN";
    }
}
