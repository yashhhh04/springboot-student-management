package com.example.studentManagement.service;

import com.example.studentManagement.exception.ResourceNotFoundException;
import com.example.studentManagement.model.Student;
import com.example.studentManagement.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public Student getStudentById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    public Student createStudent(Student student) {
        return repo.save(student);
    }

    public Student updateStudent(Long id, Student details) {
        Student s = getStudentById(id);
        s.setName(details.getName());
        s.setEmail(details.getEmail());
        s.setCourse(details.getCourse());
        return repo.save(s);
    }

    public void deleteStudent(Long id) {
        Student s = getStudentById(id);
        repo.delete(s);
    }
}
