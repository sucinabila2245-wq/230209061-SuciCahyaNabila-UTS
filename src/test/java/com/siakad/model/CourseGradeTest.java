package com.siakad.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk class CourseGrade
 * Menguji konstruktor, getter, dan setter
 */
public class CourseGradeTest {

    @Test
    void testDefaultConstructorAndSetters() {
        CourseGrade grade = new CourseGrade();

        grade.setCourseCode("IF101");
        grade.setCredits(3);
        grade.setGradePoint(3.5);

        assertEquals("IF101", grade.getCourseCode());
        assertEquals(3, grade.getCredits());
        assertEquals(3.5, grade.getGradePoint());
    }

    @Test
    void testParameterizedConstructor() {
        CourseGrade grade = new CourseGrade("CS102", 4, 4.0);

        assertEquals("CS102", grade.getCourseCode());
        assertEquals(4, grade.getCredits());
        assertEquals(4.0, grade.getGradePoint());
    }

    @Test
    void testChangeGradePoint() {
        CourseGrade grade = new CourseGrade("MA103", 2, 2.5);
        grade.setGradePoint(3.0);

        assertEquals(3.0, grade.getGradePoint());
    }

    @Test
    void testNegativeCreditsAllowed() {
        CourseGrade grade = new CourseGrade();
        grade.setCredits(-1);
        assertEquals(-1, grade.getCredits());
    }

    @Test
    void testEmptyCourseCode() {
        CourseGrade grade = new CourseGrade();
        grade.setCourseCode("");
        assertEquals("", grade.getCourseCode());
    }
}
