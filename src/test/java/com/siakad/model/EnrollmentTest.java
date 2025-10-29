package com.siakad.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class EnrollmentTest {

    @Test
    void testDefaultConstructorAndSettersGetters() {
        Enrollment enrollment = new Enrollment();

        enrollment.setEnrollmentId("ENR001");
        enrollment.setStudentId("STU123");
        enrollment.setCourseCode("CS101");
        LocalDateTime now = LocalDateTime.now();
        enrollment.setEnrollmentDate(now);
        enrollment.setStatus("PENDING");

        assertEquals("ENR001", enrollment.getEnrollmentId());
        assertEquals("STU123", enrollment.getStudentId());
        assertEquals("CS101", enrollment.getCourseCode());
        assertEquals(now, enrollment.getEnrollmentDate());
        assertEquals("PENDING", enrollment.getStatus());
    }

    @Test
    void testParameterizedConstructor() {
        LocalDateTime date = LocalDateTime.of(2025, 10, 27, 10, 0);
        Enrollment enrollment = new Enrollment(
                "ENR002",
                "STU456",
                "CS202",
                date,
                "APPROVED"
        );

        assertEquals("ENR002", enrollment.getEnrollmentId());
        assertEquals("STU456", enrollment.getStudentId());
        assertEquals("CS202", enrollment.getCourseCode());
        assertEquals(date, enrollment.getEnrollmentDate());
        assertEquals("APPROVED", enrollment.getStatus());
    }

    @Test
    void testChangeStatus() {
        Enrollment enrollment = new Enrollment();
        enrollment.setStatus("REJECTED");
        assertEquals("REJECTED", enrollment.getStatus());

        enrollment.setStatus("APPROVED");
        assertEquals("APPROVED", enrollment.getStatus());
    }
}
