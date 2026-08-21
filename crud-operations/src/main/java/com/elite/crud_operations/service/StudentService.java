package com.elite.crud_operations.service;

import com.elite.crud_operations.entity.Student;
import com.elite.crud_operations.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student student){
        Student gotStudent = studentRepository.save(student);
        return student;
    }

    public Student getStudent(int id){
         Optional<Student> student = studentRepository.findById(id);
         if(student.isPresent()){
             return student.get();
         }
         return null;
    }

    public List<Student> getAllStudent() {
        List<Student> allStudents = studentRepository.findAll();
        return allStudents;
    }

    public Student changeStudent(int id, Student studentNew) {
        Optional<Student> existingStudent = studentRepository.findById(id);

        if(existingStudent.isEmpty()){
            return null;
        }
        Student newStudent = existingStudent.get();

        newStudent.setName(studentNew.getName());
        newStudent.setAddress(studentNew.getAddress());
        newStudent.setContact(studentNew.getContact());
        newStudent.setDob(studentNew.getDob());
        return studentRepository.save(newStudent);
    }

    public boolean deleteStudent(int id){
        Optional<Student> student = studentRepository.findById(id);
        if(student.isEmpty()){
            return false;
        }
        studentRepository.deleteById(id);
        return true;
    }
}
