package main;

import dao.*;
import model.*;
import java.util.List;

public class TestDAO {

    public static void main(String[] args) {
        testStudentDAO();
        testStaffDAO();
        testCourseDAO();
        testEnrollmentDAO();
        testAuthDAO();
        testResearchProjectDAO();
    }

    // ==================== STUDENT DAO ====================
    static void testStudentDAO() {
        System.out.println("\n=== TEST StudentDAO ===");
        StudentDAO dao = new StudentDAO();

        System.out.println("getAll():");
        List<Student> students = dao.getAllStudents();
        if (students.isEmpty()) System.out.println("  (no data)");
        else students.forEach(s -> System.out.println("  " + s));

        System.out.println("getById(1):");
        Student s = dao.getStudentByID(1);
        System.out.println("  " + (s != null ? s : "not found"));
    }

    // ==================== STAFF DAO ====================
    static void testStaffDAO() {
        System.out.println("\n=== TEST StaffDAO ===");
        StaffDAO dao = new StaffDAO();

        System.out.println("getAll():");
        List<Staff> staffList = dao.getAllStaff();
        if (staffList.isEmpty()) System.out.println("  (no data)");
        else staffList.forEach(s -> System.out.println("  " + s));

        System.out.println("getById(1):");
        Staff s = dao.getStaffByID(1);
        System.out.println("  " + (s != null ? s : "not found"));
    }

    // ==================== COURSE DAO ====================
    static void testCourseDAO() {
        System.out.println("\n=== TEST CourseDAO ===");
        CourseDAO dao = new CourseDAO();

        // INSERT
        Course newCourse = new Course("BIC3034", "Test Course", 3);
        dao.addCourse(newCourse);
        System.out.println("insert(): BIC3034 inserted");

        // GET ALL
        System.out.println("getAll() setelah insert:");
        List<Course> courses = dao.getAllCourses();
        if (courses.isEmpty()) System.out.println("  (no data)");
        else courses.forEach(c -> System.out.println("  " + c));

        // GET BY CODE
        System.out.println("getByCode('BIC3034'):");
        Course c = dao.getCourseByCode("BIC3034");
        System.out.println("  " + (c != null ? c : "not found"));

        // UPDATE
        if (c != null) {
            c.setCreditHour(4);
            dao.updateCourse(c);
            Course updated = dao.getCourseByCode("BIC3034");
            System.out.println("update() creditHour -> " + (updated != null ? updated.getCreditHour() : "failed"));
        }

        // DELETE
        dao.deleteCourse("BIC3034");
        Course deleted = dao.getCourseByCode("BIC3034");
        System.out.println("delete(): " + (deleted == null ? "success, data removed" : "failed"));
    }

    // ==================== ENROLLMENT DAO ====================
    static void testEnrollmentDAO() {
        System.out.println("\n=== TEST EnrollmentDAO ===");
        EnrollmentDAO dao = new EnrollmentDAO();

        System.out.println("getAll():");
        List<Enrollment> list = dao.getAllEnrollments();
        if (list.isEmpty()) System.out.println("  (no data)");
        else list.forEach(e -> System.out.println("  " + e));

        System.out.println("getByStudent(1):");
        List<Enrollment> byStudent = dao.getEnrollmentsByStudent(1);
        if (byStudent.isEmpty()) System.out.println("  (no data)");
        else byStudent.forEach(e -> System.out.println("  " + e));
    }

    // ==================== AUTH DAO ====================
    static void testAuthDAO() {
        System.out.println("\n=== TEST AuthDAO ===");
        AuthDAO dao = new AuthDAO();

        // Test login benar
        System.out.println("login('STU001', 'password123'):");
        Object result = dao.login("STU001", "password123");
        if (result instanceof Student s) {
            System.out.println("  Login sukses sebagai STUDENT: " + s);
        } else if (result instanceof Staff st) {
            System.out.println("  Login sukses sebagai STAFF: " + st);
        } else {
            System.out.println("  Login gagal (null)");
        }

        // Test login password salah
        System.out.println("login('STU001', 'wrongpassword'):");
        Object result2 = dao.login("STU001", "wrongpassword");
        System.out.println("  " + (result2 == null ? "Login gagal (null) — correct!" : "Login berhasil (unexpected)"));

        // Test logout
        dao.logout("STU001");
        System.out.println("logout('STU001'): done");
    }

    // ==================== RESEARCH PROJECT DAO ====================
    static void testResearchProjectDAO() {
        System.out.println("\n=== TEST ResearchProjectDAO ===");
        ResearchProjectDAO dao = new ResearchProjectDAO();

        System.out.println("getAll():");
        List<ResearchProject> list = dao.getAllProjects();
        if (list.isEmpty()) System.out.println("  (no data)");
        else list.forEach(p -> System.out.println("  " + p));

        System.out.println("getById(1):");
        ResearchProject p = dao.getProjectByID(1);
        System.out.println("  " + (p != null ? p : "not found"));
    }
}
