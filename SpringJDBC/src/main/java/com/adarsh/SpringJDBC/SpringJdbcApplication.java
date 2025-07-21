package com.adarsh.SpringJDBC;

import com.adarsh.SpringJDBC.model.Student;
import com.adarsh.SpringJDBC.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class SpringJdbcApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringJdbcApplication.class, args);
		Student student = context.getBean(Student.class);
		student.setRollNo(103);
		student.setName("charan");
		student.setMarks(98);

		StudentService service = context.getBean(StudentService.class);
		service.addStudent(student);

		List<Student> studentList = service.getAll();
		System.out.println(studentList);


	}

}
