package com.yourpas.model;

import java.io.Serializable;
import java.util.Date;

public class AttendanceRecord implements Serializable {

    private Date classDate;     // Date of the lecture
    private int classNumber;    // Lecture number (e.g., 10th class)
    private boolean present;    // true = Present, false = Absent

    public AttendanceRecord(Date classDate, int classNumber, boolean present) {
        this.classDate = classDate;
        this.classNumber = classNumber;
        this.present = present;
    }

    public Date getClassDate() {
        return classDate;
    }

    public int getClassNumber() {
        return classNumber;
    }

    public boolean isPresent() {
        return present;
    }
}
