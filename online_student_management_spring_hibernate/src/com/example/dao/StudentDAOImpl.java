package com.example.dao;

import com.example.model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentDAOImpl implements StudentDAO {

    @Autowired
    private SessionFactory sessionFactory;

    private Session getSession() {
        return sessionFactory.getCurrentSession();
    }

    public void addStudent(Student student) {
        getSession().save(student);
    }

    public void updateStudent(Student student) {
        getSession().update(student);
    }

    public void deleteStudent(int id) {
        Student s = getSession().get(Student.class, id);
        if (s != null) getSession().delete(s);
    }

    public Student getStudent(int id) {
        return getSession().get(Student.class, id);
    }

    public List<Student> getAllStudents() {
        return getSession().createQuery("from Student", Student.class).list();
    }
}
