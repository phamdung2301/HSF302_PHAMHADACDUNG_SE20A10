package dungphamdac.fudn.Chapter1_exercise1.dao;

import dungphamdac.fudn.Chapter1_exercise1.pojo.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;

public class StudentDAO {
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("hsf302-chapter1");

    public Student save(Student student) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(student);
            em.getTransaction().commit();
            return student;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public Student findById(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            // Using join fetch to load books along with student (avoids LazyInitializationException outside em context)
            List<Student> list = em.createQuery("SELECT s FROM Student s LEFT JOIN FETCH s.books WHERE s.id = :id", Student.class)
                    .setParameter("id", id)
                    .getResultList();
            return list.isEmpty() ? null : list.get(0);
        } finally {
            em.close();
        }
    }

    public List<Student> findAll() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT DISTINCT s FROM Student s LEFT JOIN FETCH s.books", Student.class).getResultList();
        } finally {
            em.close();
        }
    }

    public Student update(Student student) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Student merged = em.merge(student);
            em.getTransaction().commit();
            return merged;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Student student = em.find(Student.class, id);
            if (student != null) {
                em.remove(student);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
}
