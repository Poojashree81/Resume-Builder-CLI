package com.resume.builder;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit test for simple App.
 */
public class AppTest {

    /**
     * Sample test to check if the app works.
     */
    @Test
    public void testApp() {
        // Simple assertion
        assertTrue(true);
    }

    /**
     * Example of another test method
     */
    @Test
    public void testAddition() {
        int a = 2;
        int b = 3;
        int sum = a + b;
        assertEquals(5, sum);
    }

    /**
     * Another example test
     */
    @Test
    public void testString() {
        String name = "ResumeBuilder";
        assertNotNull(name);
        assertEquals("ResumeBuilder", name);
    }
}
