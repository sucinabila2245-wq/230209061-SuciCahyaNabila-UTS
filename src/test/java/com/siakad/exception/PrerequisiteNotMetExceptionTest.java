package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PrerequisiteNotMetExceptionTest {

    @Test
    void testConstructorWithMessage() {
        PrerequisiteNotMetException exception = new PrerequisiteNotMetException("Prasyarat tidak terpenuhi");
        assertEquals("Prasyarat tidak terpenuhi", exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        Throwable cause = new IllegalArgumentException("Data prasyarat tidak valid");
        PrerequisiteNotMetException exception =
                new PrerequisiteNotMetException("Tidak memenuhi prasyarat", cause);

        assertEquals("Tidak memenuhi prasyarat", exception.getMessage());
        assertEquals(cause, exception.getCause());
    }
}
