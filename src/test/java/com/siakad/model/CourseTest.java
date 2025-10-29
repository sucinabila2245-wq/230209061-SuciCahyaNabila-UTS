package com.siakad.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk class Course
 */
public class CourseTest {

    private Course course;

    @BeforeEach
    void setUp() {
        course = new Course("IF101", "Pemrograman Dasar", 3, 40, 30, "Dr. Budi");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("IF101", course.getCourseCode());
        assertEquals("Pemrograman Dasar", course.getCourseName());
        assertEquals(3, course.getCredits());
        assertEquals(40, course.getCapacity());
        assertEquals(30, course.getEnrolledCount());
        assertEquals("Dr. Budi", course.getLecturer());
        assertTrue(course.getPrerequisites().isEmpty());
    }

    @Test
    void testSetters() {
        course.setCourseCode("IF102");
        course.setCourseName("Struktur Data");
        course.setCredits(4);
        course.setCapacity(50);
        course.setEnrolledCount(45);
        course.setLecturer("Dr. Siti");

        assertEquals("IF102", course.getCourseCode());
        assertEquals("Struktur Data", course.getCourseName());
        assertEquals(4, course.getCredits());
        assertEquals(50, course.getCapacity());
        assertEquals(45, course.getEnrolledCount());
        assertEquals("Dr. Siti", course.getLecturer());
    }

    @Test
    void testAddPrerequisite() {
        course.addPrerequisite("IF100");
        assertEquals(1, course.getPrerequisites().size());
        assertTrue(course.getPrerequisites().contains("IF100"));
    }

    @Test
    void testSetPrerequisites() {
        List<String> prereq = Arrays.asList("IF100", "IF200");
        course.setPrerequisites(prereq);

        assertEquals(2, course.getPrerequisites().size());
        assertEquals("IF100", course.getPrerequisites().get(0));
        assertEquals("IF200", course.getPrerequisites().get(1));
    }

    @Test
    void testAddPrerequisiteToNullList() {
        // Simulasi jika list-nya null
        course.setPrerequisites(null);
        course.addPrerequisite("IF999");

        assertNotNull(course.getPrerequisites());
        assertTrue(course.getPrerequisites().contains("IF999"));
    }
}
