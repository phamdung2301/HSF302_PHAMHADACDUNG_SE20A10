package dungphamdac.fudn.Chapter1_exercise1.service;

import dungphamdac.fudn.Chapter1_exercise1.pojo.Student;
import java.util.List;
import java.util.Optional;

public interface StudentService {
    Student create(Student student);
    List<Student> getAll();
    Optional<Student> getById(Long id);
    Student update(Student student);
    void deleteById(Long id);
}
