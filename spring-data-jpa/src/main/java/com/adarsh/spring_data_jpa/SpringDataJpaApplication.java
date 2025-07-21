package com.adarsh.spring_data_jpa;

import com.adarsh.spring_data_jpa.model.Student;
import com.adarsh.spring_data_jpa.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringDataJpaApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringDataJpaApplication.class, args);
		Student s1 = context.getBean(Student.class);
		Student s2 = context.getBean(Student.class);
		Student s3 = context.getBean(Student.class);

		s1.setRollNo(100);
		s1.setName("yashoda");
		s1.setMarks(99);

		s2.setRollNo(101);
		s2.setName("adarsh");
		s2.setMarks(90);

		s3.setRollNo(102);
		s3.setName("yashoda adarsh chary");
		s3.setMarks(97);

		StudentService service = context.getBean(StudentService.class);

		service.update(s3);

		service.delete(s3);

//		service.addStudent(s1);
//		service.addStudent(s2);
//		service.addStudent(s3);

		System.out.println(service.getAll());

		System.out.println();

		System.out.println(service.findById(101));

		System.out.println();

		System.out.println(service.findByName("adarsh"));
		System.out.println(service.findByMarksGreaterThanAndMarksLessThan(89  , 100));

	}

}
