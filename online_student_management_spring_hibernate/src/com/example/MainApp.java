package com.example;

import com.example.config.AppConfig;
import com.example.model.Student;
import com.example.service.StudentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        StudentService service = context.getBean(StudentService.class);

        // Add new student
        Student s1 = new Student();
        s1.setName("Kunal");
        s1.setCourse("Java Full Stack");
        s1.setFees(10000);
        service.registerStudent(s1);

        // List all students
        List<Student> list = service.listStudents();
        list.forEach(System.out::println);

        // Perform fee payment and refund (Transactional operations)
        service.payFees(s1.getId(), 2000);
        service.refundFees(s1.getId(), 500);

        context.close();
    }
}
