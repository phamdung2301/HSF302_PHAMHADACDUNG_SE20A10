package dungphamdac.fudn.Chapter1_exercise1.service;

import dungphamdac.fudn.Chapter1_exercise1.pojo.Student;
import dungphamdac.fudn.Chapter1_exercise1.repository.StudentRepository;
import dungphamdac.fudn.Chapter1_exercise1.repository.StudentRepositoryImpl;
import java.util.List;
import java.util.Optional;

public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository = new StudentRepositoryImpl();

    @Override
    public Student create(Student student) {
        validateStudent(student);
        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    @Override
    public Optional<Student> getById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Student ID cannot be null");
        }
        return Optional.ofNullable(studentRepository.findById(id));
    }

    @Override
    public Student update(Student student) {
        if (student == null || student.getId() == null) {
            throw new IllegalArgumentException("Student or Student ID cannot be null for updates");
        }
        validateStudent(student);
        return studentRepository.update(student);
    }

    @Override
    public void deleteById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Student ID cannot be null");
        }
        studentRepository.delete(id);
    }

    private void validateStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if (student.getEmail() == null || student.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Student email cannot be null or empty");
        }
        if (student.getPassword() == null || student.getPassword().trim().isEmpty()) {
            throw new IllegalArgumentException("Student password cannot be null or empty");
        }
        if (student.getFirstName() == null || student.getFirstName().trim().isEmpty()) {
            throw new IllegalArgumentException("Student first name cannot be null or empty");
        }
        if (student.getLastName() == null || student.getLastName().trim().isEmpty()) {
            throw new IllegalArgumentException("Student last name cannot be null or empty");
        }
    }
}
