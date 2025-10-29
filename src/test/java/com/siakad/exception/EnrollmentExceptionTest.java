package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EnrollmentExceptionTest {

    @Test
    void testConstructorWithMessage() {
        EnrollmentException exception = new EnrollmentException("Gagal melakukan enrollment");
        assertEquals("Gagal melakukan enrollment", exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        Throwable cause = new RuntimeException("Koneksi database gagal");
        EnrollmentException exception = new EnrollmentException("Enrollment error", cause);

        assertEquals("Enrollment error", exception.getMessage());
        assertEquals(cause, exception.getCause());
    }
}
