package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CourseFullExceptionTest {

    @Test
    void testConstructorWithMessage() {
        CourseFullException exception = new CourseFullException("Kelas sudah penuh");
        assertEquals("Kelas sudah penuh", exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        Throwable cause = new RuntimeException("Penyebab error");
        CourseFullException exception = new CourseFullException("Kelas penuh", cause);

        assertEquals("Kelas penuh", exception.getMessage());
        assertEquals(cause, exception.getCause());
    }
}
