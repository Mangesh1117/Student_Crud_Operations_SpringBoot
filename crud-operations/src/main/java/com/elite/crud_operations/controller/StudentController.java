package com.elite.crud_operations.controller;

import com.elite.crud_operations.entity.Student;
import com.elite.crud_operations.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        Student gotstudent = studentService.createStudent(student);
        return ResponseEntity.status(201).body(gotstudent);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable int id){
        Student gotStudent = studentService.getStudent(id);

        if(gotStudent==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.status(HttpStatus.OK).body(gotStudent);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudents(){
        List<Student> allStudents = studentService.getAllStudent();

        if(allStudents.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.status(HttpStatus.OK).body(allStudents);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable int id,@RequestBody Student student){
        Student gotStudent = studentService.changeStudent(id,student);

        if(gotStudent==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.status(HttpStatus.OK).body(gotStudent);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id){
        boolean isDeleted = studentService.deleteStudent(id);

        if(!isDeleted){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student NOT Deleted");
        }
        return ResponseEntity.status(HttpStatus.OK).body("Student Deleted");
    }
}
