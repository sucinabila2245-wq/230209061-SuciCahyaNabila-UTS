package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentNotFoundExceptionTest {

    @Test
    void testConstructorWithMessage() {
        StudentNotFoundException exception = new StudentNotFoundException("Mahasiswa tidak ditemukan");
        assertEquals("Mahasiswa tidak ditemukan", exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        Throwable cause = new RuntimeException("Database error");
        StudentNotFoundException exception =
                new StudentNotFoundException("Mahasiswa tidak ditemukan di sistem", cause);

        assertEquals("Mahasiswa tidak ditemukan di sistem", exception.getMessage());
        assertEquals(cause, exception.getCause());
    }
}
