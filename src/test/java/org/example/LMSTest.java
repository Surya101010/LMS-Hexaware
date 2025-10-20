package org.example;

import org.example.dao.LMSServiceImpl;
import org.example.entity.Course;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LMSTest {
    static LMSServiceImpl service;

    @BeforeAll
    static void init() {
        service = new LMSServiceImpl();
    }

    @Test
    @Order(1)
    void testAddCourse() {
        Course c = new Course(0, "JUnit Course", "Testing course", "2 weeks", 1);
        assertTrue(service.addCourse(c));
    }

    @Test
    @Order(2)
    void testGetCourseNotFound() {
        assertThrows(Exception.class, () -> service.getCourseById(-9999));
    }
}
