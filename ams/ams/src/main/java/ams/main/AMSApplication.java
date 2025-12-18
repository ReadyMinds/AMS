package ams.main;

import ams.datastore.DataStore;
import ams.entities.*;
import ams.services.*;
import ams.utils.EmailValidator;

import java.util.Scanner;

public class AMSApplication {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentServiceImpl();
    private static final TeacherService teacherService = new TeacherServiceImpl();
    private static final AttendanceService attendanceService = new AttendanceService();

    public static void main(String[] args) {
        // load all data
        DataStore.loadAll();
        System.out.println("Welcome to AMS (Core Java Console)");
        while (true) {
            showMainMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    registerStudentFlow();
                    break;
                case "2":
                    registerTeacherFlow();
                    break;
                case "3":
                    markAttendanceFlow();
                    break;
                case "4":
                    viewAttendancePercentFlow();
                    break;
                case "5":
                    uploadNotesFlow();
                    break;
                case "6":
                    postAnnouncementFlow();
                    break;
                case "7":
                    DataStore.saveAll();
                    System.out.println("Saved. Exiting.");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void showMainMenu() {
        System.out.println("\nMain Menu:");
        System.out.println("1. Register Student");
        System.out.println("2. Register Teacher");
        System.out.println("3. Mark Attendance");
        System.out.println("4. View Student Attendance % (by roll)");
        System.out.println("5. Upload Notes (teacher)");
        System.out.println("6. Post Announcement (teacher)");
        System.out.println("7. Save & Exit");
        System.out.print("Enter choice: ");
    }

    private static void registerStudentFlow() {
        System.out.println("Register Student:");
        System.out.print("Name (use dot for spaces e.g. anas.ansari): ");
        String name = scanner.nextLine().trim().toLowerCase();
        System.out.print("Roll (6 digits): ");
        String roll = scanner.nextLine().trim();
        System.out.print("Department (cse/ece/aiml): ");
        String dept = scanner.nextLine().trim().toLowerCase();
        System.out.print("Semester (number): ");
        int sem = Integer.parseInt(scanner.nextLine().trim());

        String email = name + "." + roll + "." + dept + "@mhssce.ac.in";
        System.out.println("Generated email: " + email);
        if (!EmailValidator.isValidStudentEmail(email)) {
            System.out.println("Email invalid. Abort.");
            return;
        }
        Student s = new Student();
        s.setName(name);
        s.setRollNumber(roll);
        s.setDepartment(dept);
        s.setSemester(sem);
        s.setEmail(email);

        boolean ok = studentService.registerStudent(s);
        if (ok) System.out.println("Student registered.");
        else System.out.println("Registration failed.");
    }

    private static void registerTeacherFlow() {
        System.out.println("Register Teacher:");
        System.out.print("Name (use dot for spaces e.g. ali.khan): ");
        String name = scanner.nextLine().trim().toLowerCase();
        System.out.print("Department: ");
        String dept = scanner.nextLine().trim().toLowerCase();

        String email = name + "." + dept + "@mhssce.ac.in";
        System.out.println("Generated email: " + email);
        if (!EmailValidator.isValidStaffEmail(email)) {
            System.out.println("Invalid teacher email. Aborting.");
            return;
        }
        Teacher t = new Teacher();
        t.setName(name);
        t.setDepartment(dept);
        t.setEmail(email);

        boolean ok = teacherService.registerTeacher(t);
        if (ok) System.out.println("Teacher registered.");
        else System.out.println("Registration failed.");
    }

    private static void markAttendanceFlow() {
        System.out.println("Mark Attendance:");
        System.out.print("Enter student roll (6 digits): ");
        String roll = scanner.nextLine().trim();
        Student s = studentService.findByRoll(roll);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.print("Enter subject code: ");
        String code = scanner.nextLine().trim();
        ams.datastore.DataStore.loadAll(); // ensure subjects loaded
        ams.entities.Subject sub = ams.datastore.DataStore.findSubjectByCode(code);
        if (sub == null) {
            System.out.println("Subject not found. You can still mark with subject id blank.");
        }
        System.out.print("Date (yyyy-MM-dd): ");
        String date = scanner.nextLine().trim();
        System.out.print("Present? (y/n): ");
        String p = scanner.nextLine().trim().toLowerCase();
        boolean present = p.equals("y");

        Attendance a = new Attendance();
        a.setStudentId(s.getId());
        a.setSubjectId(sub != null ? sub.getId() : null);
        a.setDate(date);
        a.setPresent(present);

        boolean ok = attendanceService.markAttendance(a);
        if (ok) System.out.println("Attendance marked.");
        else System.out.println("Failed to mark attendance.");
    }

    private static void viewAttendancePercentFlow() {
        System.out.print("Enter student roll: ");
        String roll = scanner.nextLine().trim();
        Student s = studentService.findByRoll(roll);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        double percent = PerformanceCalculator.calculateAttendancePercent(s.getId());
        System.out.printf("Attendance for %s = %.2f%%\n", s.getName(), percent);
    }

    private static void uploadNotesFlow() {
        System.out.println("Upload Notes:");
        System.out.print("Teacher email: ");
        String email = scanner.nextLine().trim().toLowerCase();
        Teacher t = ams.datastore.DataStore.findTeacherByEmail(email);
        if (t == null) {
            System.out.println("Teacher not found. Register teacher first.");
            return;
        }
        System.out.print("Title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Subject code: ");
        String code = scanner.nextLine().trim();
        Subject sub = ams.datastore.DataStore.findSubjectByCode(code);
        String subjectId = (sub != null) ? sub.getId() : null;
        System.out.print("File path (just text path): ");
        String fp = scanner.nextLine().trim();

        Notes n = new Notes();
        n.setTitle(title);
        n.setSubjectId(subjectId);
        n.setUploadedByTeacherId(t.getId());
        n.setFilePath(fp);

        boolean ok = teacherService.uploadNotes(n);
        if (ok) System.out.println("Notes uploaded.");
        else System.out.println("Upload failed.");
    }

    private static void postAnnouncementFlow() {
        System.out.println("Post Announcement:");
        System.out.print("Teacher email: ");
        String email = scanner.nextLine().trim().toLowerCase();
        Teacher t = ams.datastore.DataStore.findTeacherByEmail(email);1
        if (t == null) {
            System.out.println("Teacher not found.");
            return;
        }
        System.out.print("Title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Message: ");
        String msg = scanner.nextLine().trim();

        Announcement a = new Announcement();
        a.setTitle(title);
        a.setDescription(msg);
        a.setCreatedByTeacherId(t.getId());

        boolean ok = teacherService.postAnnouncement(a);
        if (ok) System.out.println("Announcement posted.");
        else System.out.println("Failed.");
    }
}
