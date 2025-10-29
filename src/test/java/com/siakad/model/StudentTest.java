package com.siakad.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    @Test
    void testDefaultConstructorAndSetters() {
        Student student = new Student();
        student.setStudentId("S001");
        student.setName("Suci Cahya");
        student.setEmail("suci@example.com");
        student.setMajor("Informatika");
        student.setSemester(5);
        student.setGpa(3.75);
        student.setAcademicStatus("ACTIVE");

        assertEquals("S001", student.getStudentId());
        assertEquals("Suci Cahya", student.getName());
        assertEquals("suci@example.com", student.getEmail());
        assertEquals("Informatika", student.getMajor());
        assertEquals(5, student.getSemester());
        assertEquals(3.75, student.getGpa());
        assertEquals("ACTIVE", student.getAcademicStatus());
    }

    @Test
    void testParameterizedConstructor() {
        Student student = new Student(
                "S002",
                "Cahya Nabila",
                "cahya@example.com",
                "Sistem Informasi",
                3,
                3.50,
                "PROBATION"
        );

        assertEquals("S002", student.getStudentId());
        assertEquals("Cahya Nabila", student.getName());
        assertEquals("cahya@example.com", student.getEmail());
        assertEquals("Sistem Informasi", student.getMajor());
        assertEquals(3, student.getSemester());
        assertEquals(3.50, student.getGpa());
        assertEquals("PROBATION", student.getAcademicStatus());
    }
}
