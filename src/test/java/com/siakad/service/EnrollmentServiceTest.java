package com.siakad.service;

import com.siakad.exception.*;
import com.siakad.model.Course;
import com.siakad.model.Enrollment;
import com.siakad.model.Student;
import com.siakad.repository.CourseRepository;
import com.siakad.repository.StudentRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit Test untuk EnrollmentService
 * Menggunakan kombinasi STUB dan MOCK
 */

public class EnrollmentServiceTest {

    private StudentRepository studentRepository;
    private CourseRepository courseRepository;
    private NotificationService notificationService;
    private GradeCalculator gradeCalculator;
    private EnrollmentService enrollmentService;

    @BeforeEach
    public void setup() {
        // Inisialisasi mock dependency
        studentRepository = mock(StudentRepository.class);
        courseRepository = mock(CourseRepository.class);
        notificationService = mock(NotificationService.class);
        gradeCalculator = mock(GradeCalculator.class);

        // Inisialisasi service yang akan diuji
        enrollmentService = new EnrollmentService(
                studentRepository,
                courseRepository,
                notificationService,
                gradeCalculator
        );
    }

    // ======================================================
    // =============== TEST DENGAN MOCK =====================
    // ======================================================

    @Test
    public void testEnrollCourse_Success() {
        Student student = new Student("S001", "Budi", "budi@mail.com",
                "Informatika", 5, 3.5, "ACTIVE");
        Course course = new Course("CS101", "Pemrograman Java", 3, 30, 20, "Pak Andi");

        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(course);
        when(courseRepository.isPrerequisiteMet("S001", "CS101")).thenReturn(true);

        Enrollment enrollment = enrollmentService.enrollCourse("S001", "CS101");

        assertNotNull(enrollment);
        assertEquals("S001", enrollment.getStudentId());
        assertEquals("CS101", enrollment.getCourseCode());
        assertEquals("APPROVED", enrollment.getStatus());

        verify(courseRepository).update(course);
        verify(notificationService).sendEmail(eq("budi@mail.com"),
                eq("Enrollment Confirmation"),
                contains("Pemrograman Java"));
    }

    @Test
    public void testEnrollCourse_StudentNotFound() {
        when(studentRepository.findById("S999")).thenReturn(null);

        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.enrollCourse("S999", "CS101"));
    }

    @Test
    public void testEnrollCourse_StudentSuspended() {
        Student student = new Student("S002", "Ayu", "ayu@mail.com",
                "Sistem Informasi", 3, 3.2, "SUSPENDED");
        when(studentRepository.findById("S002")).thenReturn(student);

        assertThrows(EnrollmentException.class, () ->
                enrollmentService.enrollCourse("S002", "CS101"));
    }

    @Test
    public void testEnrollCourse_CourseNotFound() {
        Student student = new Student("S003", "Doni", "doni@mail.com",
                "Teknik Komputer", 4, 3.0, "ACTIVE");

        when(studentRepository.findById("S003")).thenReturn(student);
        when(courseRepository.findByCourseCode("INVALID")).thenReturn(null);

        assertThrows(CourseNotFoundException.class, () ->
                enrollmentService.enrollCourse("S003", "INVALID"));
    }

    @Test
    public void testEnrollCourse_CourseFull() {
        Student student = new Student("S004", "Rina", "rina@mail.com",
                "Teknik Elektro", 2, 3.0, "ACTIVE");
        Course course = new Course("CS102", "Basis Data", 3, 30, 30, "Bu Sari");

        when(studentRepository.findById("S004")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS102")).thenReturn(course);

        assertThrows(CourseFullException.class, () ->
                enrollmentService.enrollCourse("S004", "CS102"));
    }

    @Test
    public void testEnrollCourse_PrerequisiteNotMet() {
        Student student = new Student("S005", "Tono", "tono@mail.com",
                "Informatika", 4, 3.1, "ACTIVE");
        Course course = new Course("CS103", "Algoritma", 3, 30, 10, "Pak Budi");

        when(studentRepository.findById("S005")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS103")).thenReturn(course);
        when(courseRepository.isPrerequisiteMet("S005", "CS103")).thenReturn(false);

        assertThrows(PrerequisiteNotMetException.class, () ->
                enrollmentService.enrollCourse("S005", "CS103"));
    }

    // ======================================================
    // =============== TEST DENGAN STUB =====================
    // ======================================================

    @Test
    public void testValidateCreditLimit_WithinLimit() {
        Student student = new Student("S006", "Cici", "cici@mail.com",
                "Informatika", 5, 3.8, "ACTIVE");

        when(studentRepository.findById("S006")).thenReturn(student);
        when(gradeCalculator.calculateMaxCredits(3.8)).thenReturn(24);

        boolean result = enrollmentService.validateCreditLimit("S006", 20);
        assertTrue(result);
    }

    @Test
    public void testValidateCreditLimit_ExceedsLimit() {
        Student student = new Student("S007", "Andi", "andi@mail.com",
                "Sistem Informasi", 3, 2.5, "ACTIVE");

        when(studentRepository.findById("S007")).thenReturn(student);
        when(gradeCalculator.calculateMaxCredits(2.5)).thenReturn(18);

        boolean result = enrollmentService.validateCreditLimit("S007", 22);
        assertFalse(result);
    }

    @Test
    public void testValidateCreditLimit_StudentNotFound() {
        when(studentRepository.findById("S888")).thenReturn(null);

        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.validateCreditLimit("S888", 20));
    }

    @Test
    public void testDropCourse_Success() {
        Student student = new Student("S009", "Mila", "mila@mail.com",
                "Informatika", 5, 3.0, "ACTIVE");
        Course course = new Course("CS105", "Struktur Data", 3, 30, 15, "Bu Rani");

        when(studentRepository.findById("S009")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS105")).thenReturn(course);

        enrollmentService.dropCourse("S009", "CS105");

        assertEquals(14, course.getEnrolledCount());
        verify(courseRepository).update(course);
        verify(notificationService).sendEmail(eq("mila@mail.com"),
                eq("Course Drop Confirmation"),
                contains("Struktur Data"));
    }

    @Test
    public void testDropCourse_StudentNotFound() {
        when(studentRepository.findById("S999")).thenReturn(null);

        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.dropCourse("S999", "CS105"));
    }

    @Test
    public void testDropCourse_CourseNotFound() {
        Student student = new Student("S010", "Reno", "reno@mail.com",
                "Teknik Informatika", 6, 3.1, "ACTIVE");

        when(studentRepository.findById("S010")).thenReturn(student);
        when(courseRepository.findByCourseCode("INVALID")).thenReturn(null);

        assertThrows(CourseNotFoundException.class, () ->
                enrollmentService.dropCourse("S010", "INVALID"));
    }
}
