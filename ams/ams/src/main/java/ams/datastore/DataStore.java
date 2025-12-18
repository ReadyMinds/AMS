package ams.datastore;

import ams.entities.*;
import ams.utils.JsonUtil;

import java.util.ArrayList;
import java.util.List;

public class DataStore {
    public static List<Student> students = new ArrayList<>();
    public static List<Teacher> teachers = new ArrayList<>();
    public static List<Mentor> mentors = new ArrayList<>();
    public static List<Subject> subjects = new ArrayList<>();
    public static List<Notes> notes = new ArrayList<>();
    public static List<LabWork> labWorks = new ArrayList<>();
    public static List<Attendance> attendances = new ArrayList<>();
    public static List<Announcement> announcements = new ArrayList<>();

    private static final String DATA_FOLDER = "data";

    public static void loadAll() {
        students = JsonUtil.readList(DATA_FOLDER + "/students.json", Student.class);
        if (students == null) students = new ArrayList<>();

        teachers = JsonUtil.readList(DATA_FOLDER + "/teachers.json", Teacher.class);
        if (teachers == null) teachers = new ArrayList<>();

        mentors = JsonUtil.readList(DATA_FOLDER + "/mentors.json", Mentor.class);
        if (mentors == null) mentors = new ArrayList<>();

        subjects = JsonUtil.readList(DATA_FOLDER + "/subjects.json", Subject.class);
        if (subjects == null) subjects = new ArrayList<>();

        notes = JsonUtil.readList(DATA_FOLDER + "/notes.json", Notes.class);
        if (notes == null) notes = new ArrayList<>();

        labWorks = JsonUtil.readList(DATA_FOLDER + "/labwork.json", LabWork.class);
        if (labWorks == null) labWorks = new ArrayList<>();

        attendances = JsonUtil.readList(DATA_FOLDER + "/attendance.json", Attendance.class);
        if (attendances == null) attendances = new ArrayList<>();

        announcements = JsonUtil.readList(DATA_FOLDER + "/announcements.json", Announcement.class);
        if (announcements == null) announcements = new ArrayList<>();
    }

    public static void saveAll() {
        JsonUtil.writeList(DATA_FOLDER + "/students.json", students);
        JsonUtil.writeList(DATA_FOLDER + "/teachers.json", teachers);
        JsonUtil.writeList(DATA_FOLDER + "/mentors.json", mentors);
        JsonUtil.writeList(DATA_FOLDER + "/subjects.json", subjects);
        JsonUtil.writeList(DATA_FOLDER + "/notes.json", notes);
        JsonUtil.writeList(DATA_FOLDER + "/labwork.json", labWorks);
        JsonUtil.writeList(DATA_FOLDER + "/attendance.json", attendances);
        JsonUtil.writeList(DATA_FOLDER + "/announcements.json", announcements);
    }

    // helpers
    public static Student findStudentByRoll(String roll) {
        if (roll == null) return null;
        for (Student s : students) {
            if (roll.equals(s.getRollNumber())) return s;
        }
        return null;
    }

    public static Teacher findTeacherByEmail(String email) {
        if (email == null) return null;
        for (Teacher t : teachers) {
            if (email.equalsIgnoreCase(t.getEmail())) return t;
        }
        return null;
    }

    public static Subject findSubjectByCode(String code) {
        if (code == null) return null;
        for (Subject sub : subjects) {
            if (code.equalsIgnoreCase(sub.getCode())) return sub;
        }
        return null;
    }
}
