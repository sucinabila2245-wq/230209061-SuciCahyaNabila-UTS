package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CourseNotFoundExceptionTest {

    @Test
    void testConstructorWithMessage() {
        CourseNotFoundException exception = new CourseNotFoundException("Mata kuliah tidak ditemukan");
        assertEquals("Mata kuliah tidak ditemukan", exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        Throwable cause = new RuntimeException("Database error");
        CourseNotFoundException exception = new CourseNotFoundException("Data tidak ada", cause);

        assertEquals("Data tidak ada", exception.getMessage());
        assertEquals(cause, exception.getCause());
    }
}
