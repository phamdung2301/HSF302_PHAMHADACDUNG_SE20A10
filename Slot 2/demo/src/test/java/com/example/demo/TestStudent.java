package com.example.demo;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.test.annotation.Commit;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
@Commit
public class TestStudent {

    @Autowired
    private StudentService studentService;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    public void testCreateAndUpdateStudent() {

        // CREATE STUDENT
        Student createdStudent =
                studentService.createStudent(
                        "Nguyen Van A",
                        "a@fpt.edu.vn",
                        20
                );

        entityManager.flush();

        Long studentId = createdStudent.getId();

        // UPDATE EMAIL
        studentService.updateStudentEmail(
                studentId,
                "a.updated@fpt.edu.vn"
        );

        entityManager.flush();

        // ASSERT AFTER UPDATE EMAIL
        Student updatedEmailStudent =
                entityManager.find(Student.class, studentId);

        assertNotNull(updatedEmailStudent);

        assertEquals(
                "a.updated@fpt.edu.vn",
                updatedEmailStudent.getEmail()
        );

        // UPDATE FULL STUDENT
        studentService.updateStudent(
                studentId,
                "Tran Van B",
                "b@fpt.edu.vn",
                25
        );

        entityManager.flush();
        entityManager.clear();

        // GET FINAL DATA FROM DATABASE
        Student finalStudent =
                entityManager.find(Student.class, studentId);

        // FINAL ASSERTIONS
        assertNotNull(finalStudent);

        assertEquals(
                "Tran Van B",
                finalStudent.getFullName()
        );

        assertEquals(
                "b@fpt.edu.vn",
                finalStudent.getEmail()
        );

        assertEquals(
                25,
                finalStudent.getAge()
        );
    }
}