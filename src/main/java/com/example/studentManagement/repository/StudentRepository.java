package com.example.studentManagement.repository;

import com.example.studentManagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
public interface StudentRepository extends JpaRepository<Student, Long>{

}
