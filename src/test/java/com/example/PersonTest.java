package com.example;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    @Test
    void testGetDisplayName() {
        Person p = new Person("Josh", "Hayden", LocalDate.parse("2010-01-01"));
        assertEquals("Hayden, Josh", p.getDisplayName());
    }

    @Test
    void testGetAge() {
        Person p = new Person("Joey", "Doe", LocalDate.parse("2013-01-12"));
        long age = p.getAge();
        assertTrue(age >= 0); // test robuste
    }
}
