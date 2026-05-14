package com.example.demo.service;

import com.example.demo.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentService {

    @PersistenceContext
    private EntityManager em;

    public Student createStudent(String fullName,
                                 String email,
                                 int age) {

        Student s = new Student(fullName, email, age);

        em.persist(s);

        return s;
    }

    @Transactional(readOnly = true)
    public Student findStudentById(Long id) {
        return em.find(Student.class, id);
    }

    public void updateStudentEmail(Long id,
                                   String newEmail) {

        Student s = em.find(Student.class, id);

        if (s != null) {
            s.setEmail(newEmail);
        }
    }

    public void deleteStudent(Long id) {

        Student s = em.find(Student.class, id);

        if (s != null) {
            em.remove(s);
        }
    }

    @Transactional(readOnly = true)
    public List<Student> findStudentsByAge(int age) {

        TypedQuery<Student> query = em.createQuery(
                "SELECT s FROM Student s WHERE s.age = :age",
                Student.class
        );

        query.setParameter("age", age);

        return query.getResultList();
    }
    @Transactional
    public Student updateStudent(
            Long id,
            String fullName,
            String email,
            Integer age
    ) {

        Student student = em.find(Student.class, id);

        if (student != null) {

            student.setFullName(fullName);
            student.setEmail(email);
            student.setAge(age);
        }

        return student;
    }
}