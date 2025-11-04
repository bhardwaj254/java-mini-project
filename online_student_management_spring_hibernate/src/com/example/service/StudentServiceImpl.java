package com.example.service;

import com.example.dao.StudentDAO;
import com.example.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentDAO dao;

    public void registerStudent(Student student) {
        dao.addStudent(student);
    }

    public void modifyStudent(Student student) {
        dao.updateStudent(student);
    }

    public void removeStudent(int id) {
        dao.deleteStudent(id);
    }

    public Student findStudent(int id) {
        return dao.getStudent(id);
    }

    public List<Student> listStudents() {
        return dao.getAllStudents();
    }

    public void payFees(int id, double amount) {
        Student s = dao.getStudent(id);
        if (s != null) {
            s.setFees(s.getFees() + amount);
            dao.updateStudent(s);
            System.out.println("Fees paid: " + amount);
        }
    }

    public void refundFees(int id, double amount) {
        Student s = dao.getStudent(id);
        if (s != null && s.getFees() >= amount) {
            s.setFees(s.getFees() - amount);
            dao.updateStudent(s);
            System.out.println("Fees refunded: " + amount);
        }
    }
}
