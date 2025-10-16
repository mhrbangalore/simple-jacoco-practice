package com.mohan;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;

import static org.junit.jupiter.api.Assertions.*;

public class StringClassTest {

    StringClass stringClass;

    @BeforeEach
    public void setUp(){
        stringClass = new StringClass();
    }

    @Test
    void testNullInput(){
        assertThrows(IllegalArgumentException.class, () -> {
            stringClass.getStringValue(null);
        });
    }

    @Test
    void testEmptyInput(){
        assertEquals("Empty String", stringClass.getStringValue(""));
    }

    @Test
    void testSuccessUpperCase(){
        assertEquals("MOHAN", stringClass.getStringValue("mohan"));
    }

    @Test
    void testStringEmpty(){
        assertEquals("Whitespace", stringClass.getStringValue(" "));
    }
}
