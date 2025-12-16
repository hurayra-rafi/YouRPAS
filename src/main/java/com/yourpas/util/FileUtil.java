package com.yourpas.util;

import com.yourpas.model.Course;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {

    // Folder where all course files are stored
    private static final String DATA_FOLDER = "courses";

    // Static block runs once when program starts
    static {
        File folder = new File(DATA_FOLDER);
        if (!folder.exists()) {
            folder.mkdir();
        }
    }

    // ==================================================
    // SAVE COURSE (Create or Update)
    // ==================================================
    public static void saveCourse(Course course) {

        String fileName = DATA_FOLDER + File.separator
                + course.getCourseCode() + "_"
                + course.getSection() + ".dat";

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(
                             new FileOutputStream(fileName))) {

            oos.writeObject(course);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ==================================================
    // LOAD SINGLE COURSE
    // ==================================================
    public static Course loadCourse(String courseCode, String section) {

        String fileName = DATA_FOLDER + File.separator
                + courseCode + "_" + section + ".dat";

        File file = new File(fileName);
        if (!file.exists()) {
            return null;
        }

        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream(file))) {

            return (Course) ois.readObject();

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    // ==================================================
    // LOAD ALL COURSES
    // ==================================================
    public static List<Course> loadAllCourses() {

        List<Course> courses = new ArrayList<>();
        File folder = new File(DATA_FOLDER);

        File[] files = folder.listFiles((dir, name) -> name.endsWith(".dat"));

        if (files == null) return courses;

        for (File file : files) {
            try (ObjectInputStream ois =
                         new ObjectInputStream(
                                 new FileInputStream(file))) {

                Course course = (Course) ois.readObject();
                courses.add(course);

            } catch (IOException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        return courses;
    }

    // ==================================================
    // DELETE COURSE
    // ==================================================
    public static boolean deleteCourse(String courseCode, String section) {

        String fileName = DATA_FOLDER + File.separator
                + courseCode + "_" + section + ".dat";

        File file = new File(fileName);
        return file.exists() && file.delete();
    }
}
