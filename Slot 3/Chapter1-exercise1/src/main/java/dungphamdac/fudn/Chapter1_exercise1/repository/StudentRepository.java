package dungphamdac.fudn.Chapter1_exercise1.repository;

import dungphamdac.fudn.Chapter1_exercise1.pojo.Student;
import java.util.List;

public interface StudentRepository {
    Student save(Student student);
    Student findById(Long id);
    List<Student> findAll();
    Student update(Student student);
    void delete(Long id);
}
