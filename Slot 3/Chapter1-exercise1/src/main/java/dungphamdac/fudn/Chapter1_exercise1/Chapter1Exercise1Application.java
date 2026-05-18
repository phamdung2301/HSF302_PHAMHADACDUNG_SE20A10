package dungphamdac.fudn.Chapter1_exercise1;

import dungphamdac.fudn.Chapter1_exercise1.pojo.Student;
import dungphamdac.fudn.Chapter1_exercise1.service.StudentService;
import dungphamdac.fudn.Chapter1_exercise1.service.StudentServiceImpl;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

import java.util.List;
import java.util.Optional;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class Chapter1Exercise1Application {

	public static void main(String[] args) {
		System.setProperty("spring.devtools.restart.enabled", "false");
		SpringApplication.run(Chapter1Exercise1Application.class, args);

		StudentService studentService = new StudentServiceImpl();

		try {
			// 1) CREATE
			Student s = new Student();
			s.setEmail("traltb@fe.edu.vn");
			s.setPassword("1234567");
			s.setFirstName("Tra");
			s.setLastName("LTB");
			s.setMarks(85);

			Student created = studentService.create(s);
			System.out.println("CREATE OK -> id: " + created.getId());

			// 2) READ ALL
			List<Student> all = studentService.getAll();
			System.out.println("TOTAL STUDENTS: " + all.size());

			// 3) READ BY ID
			Optional<Student> byId = studentService.getById(created.getId());
			System.out.println("FIND BY ID: " + byId.orElse(null));

			// 4) UPDATE
			created.setFirstName("LeThi");
			created.setMarks(95);
			Student updated = studentService.update(created);
			System.out.println("UPDATE OK -> firstName: " + updated.getFirstName() + ", marks: " + updated.getMarks());

			// 5) DELETE
			studentService.deleteById(updated.getId());
			System.out.println("DELETE OK -> id: " + updated.getId());

		} catch (Exception e) {
			System.err.println("\n=================================================");
			System.err.println("   ERROR RUNNING JPAF / DATABASE CONNECTION      ");
			System.err.println("=================================================");
			System.err.println("Message: " + e.getMessage());
			System.err.println("Please check that:");
			System.err.println("1. SQL Server is running locally on port 1433.");
			System.err.println("2. The database 'slot3' exists in your SQL Server.");
			System.err.println("3. The credentials (sa / phamdung.2301) in persistence.xml are correct.");
			System.err.println("Details:");
			e.printStackTrace();
			System.err.println("=================================================");
		}
	}
}
