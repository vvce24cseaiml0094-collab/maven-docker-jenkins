package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class HelloWorldTest {

    @Test
    public void testGetMessage() {
        String result = HelloWorld.getMessage();

        assertEquals("Hello from Docker and Jenkins!", result);
    }
}

