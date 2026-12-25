package com.example.studentcrud.service;

import com.example.studentcrud.model.Student;
import com.example.studentcrud.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository){
        this.repository = repository;
    }

    public Student addStudent(Student student){
        return repository.save(student);
    }

    public List<Student> getAllStudents(){
        return repository.findAll();
    }

    public Student getStudentById(Integer id){
        return repository.findById(id);
    }

    public boolean updateStudent(Integer id, Student student){
        student.setId(id);
        return repository.update(student) > 0;
    }

    public boolean deleteStudent(Integer id){
        return repository.delete(id) > 0;
    }
}
