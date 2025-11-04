package com.example.service;

import com.example.model.Student;
import java.util.List;

public interface StudentService {
    void registerStudent(Student student);
    void modifyStudent(Student student);
    void removeStudent(int id);
    Student findStudent(int id);
    List<Student> listStudents();
    void payFees(int id, double amount);
    void refundFees(int id, double amount);
}
