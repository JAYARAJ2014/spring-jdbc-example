package com.jayinc.spring_jdbc_example;

import com.jayinc.spring_jdbc_example.model.Student;
import com.jayinc.spring_jdbc_example.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringJdbcExampleApplication {

    public static void main(String[] args) {
        var context = SpringApplication.run(SpringJdbcExampleApplication.class, args);
        var student = context.getBean(Student.class);

        student.setRollNo(1001);
        student.setName("jay");
        student.setMarks(78);

        var studentService = context.getBean(StudentService.class);
//        studentService.addStudent(student);
        var students = studentService.getStudents();

        students.forEach((s)->{
            System.out.println("RollNo:"+ s.getRollNo() + ", Name: " + s.getName() + "\t Marks:" + s.getMarks());
        });

        System.out.println("Fetched " + students.size() + " Records");
    }

}
