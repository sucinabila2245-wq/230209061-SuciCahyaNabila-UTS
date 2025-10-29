package com.siakad.service;

import com.siakad.model.CourseGrade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Test untuk class GradeCalculator
 * Menguji:
 * - calculateGPA()
 * - determineAcademicStatus()
 * - calculateMaxCredits()
 */
public class GradeCalculatorTest {

    private GradeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new GradeCalculator();
    }

    // -------------------------------
    // TEST UNTUK METHOD calculateGPA()
    // -------------------------------

    @Test
    void testCalculateGPA_NormalCase() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("PBO", 3, 4.0),
                new CourseGrade("Basis Data", 3, 3.0),
                new CourseGrade("Jarkom", 2, 2.5)
        );

        double result = calculator.calculateGPA(grades);
        assertEquals(3.25, result, 0.01);
    }

    @Test
    void testCalculateGPA_EmptyList() {
        double result = calculator.calculateGPA(Collections.emptyList());
        assertEquals(0.0, result);
    }

    @Test
    void testCalculateGPA_NullList() {
        double result = calculator.calculateGPA(null);
        assertEquals(0.0, result);
    }

    @Test
    void testCalculateGPA_InvalidGradePoint() {
        List<CourseGrade> grades = List.of(new CourseGrade("AI", 3, 4.5));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGPA(grades));
    }

    @Test
    void testCalculateGPA_ZeroCredits() {
        List<CourseGrade> grades = List.of(new CourseGrade("Algoritma", 0, 3.0));
        double result = calculator.calculateGPA(grades);
        assertEquals(0.0, result);
    }

    // ---------------------------------------
    // TEST UNTUK METHOD determineAcademicStatus()
    // ---------------------------------------

    @Test
    void testDetermineStatus_Semester1_Active() {
        assertEquals("ACTIVE", calculator.determineAcademicStatus(2.5, 1));
    }

    @Test
    void testDetermineStatus_Semester1_Probation() {
        assertEquals("PROBATION", calculator.determineAcademicStatus(1.5, 1));
    }

    @Test
    void testDetermineStatus_Semester3_Probation() {
        assertEquals("PROBATION", calculator.determineAcademicStatus(2.1, 3));
    }

    @Test
    void testDetermineStatus_Semester3_Suspended() {
        assertEquals("SUSPENDED", calculator.determineAcademicStatus(1.8, 3));
    }

    @Test
    void testDetermineStatus_Semester5_Active() {
        assertEquals("ACTIVE", calculator.determineAcademicStatus(3.2, 6));
    }

    @Test
    void testDetermineStatus_Semester5_Probation() {
        assertEquals("PROBATION", calculator.determineAcademicStatus(2.3, 6));
    }

    @Test
    void testDetermineStatus_Semester5_Suspended() {
        assertEquals("SUSPENDED", calculator.determineAcademicStatus(1.5, 6));
    }

    @Test
    void testDetermineStatus_InvalidGPA() {
        assertThrows(IllegalArgumentException.class, () -> calculator.determineAcademicStatus(4.5, 2));
    }

    @Test
    void testDetermineStatus_InvalidSemester() {
        assertThrows(IllegalArgumentException.class, () -> calculator.determineAcademicStatus(3.0, 0));
    }

    // ---------------------------------
    // TEST UNTUK METHOD calculateMaxCredits()
    // ---------------------------------

    @Test
    void testCalculateMaxCredits_24SKS() {
        assertEquals(24, calculator.calculateMaxCredits(3.2));
    }

    @Test
    void testCalculateMaxCredits_21SKS() {
        assertEquals(21, calculator.calculateMaxCredits(2.7));
    }

    @Test
    void testCalculateMaxCredits_18SKS() {
        assertEquals(18, calculator.calculateMaxCredits(2.1));
    }

    @Test
    void testCalculateMaxCredits_15SKS() {
        assertEquals(15, calculator.calculateMaxCredits(1.8));
    }

    @Test
    void testCalculateMaxCredits_InvalidGPA() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateMaxCredits(-0.5));
    }
}
