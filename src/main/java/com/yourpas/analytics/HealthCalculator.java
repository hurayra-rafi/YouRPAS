package com.yourpas.analytics;

import com.yourpas.model.Course;

public class HealthCalculator {

    // Weight distribution
    private static final double ATTENDANCE_WEIGHT = 0.05;
    private static final double QUIZ_WEIGHT = 0.20;
    private static final double ASSIGNMENT_WEIGHT = 0.10;
    private static final double MID_WEIGHT = 0.25;
    private static final double CONSISTENCY_WEIGHT = 0.40;

    public static double calculateHealthScore(Course course) {

        double attendanceScore =
                course.getAttendancePercentage() * ATTENDANCE_WEIGHT;

        double quizScore =
                course.getQuizAverage() * QUIZ_WEIGHT;

        double assignmentScore =
                course.getAssignmentAverage() * ASSIGNMENT_WEIGHT;

        double midScore =
                course.getMidPercentage() * MID_WEIGHT;

        double consistencyScore =
                course.getConsistencyPercentage() * CONSISTENCY_WEIGHT;

        return attendanceScore
                + quizScore
                + assignmentScore
                + midScore
                + consistencyScore;
    }
}
