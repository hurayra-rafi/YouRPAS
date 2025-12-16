package com.yourpas.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Course implements Serializable {

    private String courseCode;
    private String courseTitle;
    private String section;
private int consistencyPercentage; // 0–100
private double quizAverage = 100;
private double assignmentAverage = 100;
private double midPercentage = 100;
    // Attendance storage (max 25)
    private List<AttendanceRecord> attendanceList = new ArrayList<>();

    // Rule flag
    private boolean explanationRequired = false;

    public Course(String courseCode, String courseTitle, String section) {
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.section = section;
    }

    // ---------- Getters ----------
    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public String getSection() {
        return section;
    }
public void setConsistencyPercentage(int consistencyPercentage) {
    if (consistencyPercentage < 0) consistencyPercentage = 0;
    if (consistencyPercentage > 100) consistencyPercentage = 100;
    this.consistencyPercentage = consistencyPercentage;
}


public int getConsistencyPercentage() {
    return consistencyPercentage;
}

public double getQuizAverage() {
    return quizAverage;
}

public double getAssignmentAverage() {
    return assignmentAverage;
}

public double getMidPercentage() {
    return midPercentage;
}

    // ---------- Attendance Logic ----------
    public void addAttendance(AttendanceRecord record) {
        if (attendanceList.size() < 25) {
            attendanceList.add(record);
            checkExplanationRequirement();
        }
    }

    public int getTotalClasses() {
        return attendanceList.size();
    }

    public int getPresentCount() {
        int count = 0;
        for (AttendanceRecord r : attendanceList) {
            if (r.isPresent()) {
                count++;
            }
        }
        return count;
    }

    public int getAbsentCount() {
        return getTotalClasses() - getPresentCount();
    }

    public double getAttendancePercentage() {
        if (attendanceList.isEmpty()) return 0;
        return (getPresentCount() * 100.0) / attendanceList.size();
    }

    // ---------- Explanation Rule ----------
    private void checkExplanationRequirement() {
        if (getAbsentCount() >= 6) {
            explanationRequired = true;
        }
    }

    public boolean isExplanationRequired() {
        return explanationRequired;
    }
}
