package dungphamdac.fudn.Chapter1_exercise1.repository;

import dungphamdac.fudn.Chapter1_exercise1.dao.StudentDAO;
import dungphamdac.fudn.Chapter1_exercise1.pojo.Student;
import java.util.List;

public class StudentRepositoryImpl implements StudentRepository {

    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    public Student save(Student student) {
        return studentDAO.save(student);
    }

    @Override
    public Student findById(Long id) {
        return studentDAO.findById(id);
    }

    @Override
    public List<Student> findAll() {
        return studentDAO.findAll();
    }

    @Override
    public Student update(Student student) {
        return studentDAO.update(student);
    }

    @Override
    public void delete(Long id) {
        studentDAO.delete(id);
    }
}
