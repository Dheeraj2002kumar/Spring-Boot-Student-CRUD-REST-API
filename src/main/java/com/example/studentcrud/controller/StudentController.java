package com.example.studentcrud.controller;

import com.example.studentcrud.model.Student;
import com.example.studentcrud.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service){
        this.service = service;
    }

    // create
    @PostMapping
    public ResponseEntity<Student> addStudent(
            @RequestBody Student student
    ){
        Student saved = service.addStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // read all
    @GetMapping
    public List<Student> getAllStudent(){
        return service.getAllStudents();
    }

    // read by id
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Integer id){
        Student student = service.getStudentById(id);

        if (student == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(student);
    }

    // update
    @PutMapping("/{id}")
    public ResponseEntity<String> updateStudent(
            @PathVariable Integer id,
            @RequestBody Student student
    ){
        boolean updated = service.updateStudent(id, student);

        if (!updated){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Student updated successfull");
    }

    // delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(
            @PathVariable Integer id
    ){
        boolean deleted = service.deleteStudent(id);

        if (!deleted){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
