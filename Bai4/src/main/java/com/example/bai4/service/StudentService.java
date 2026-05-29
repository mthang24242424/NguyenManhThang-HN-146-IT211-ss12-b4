package com.example.bai4.service;

import com.example.bai4.exception.StudentNotFoundException;
import com.example.bai4.model.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentService {
    private static final Logger logger = LoggerFactory.getLogger(StudentService.class);

    private final List<Student> students = new ArrayList<>();
    private final AtomicLong currentId = new AtomicLong(0);

    public List<Student> getAllStudents() {
        return students;
    }

    public Student getStudentById(Long id) {
        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {
                    StudentNotFoundException exception = new StudentNotFoundException(id);
                    logger.warn(exception.getMessage());
                    return exception;
                });
    }

    public Student createStudent(Student student) {
        student.setId(currentId.incrementAndGet());
        students.add(student);
        logger.info("Created student successfully: {}", student);
        return student;
    }

    public Student updateStudent(Long id, Student updatedStudent) {
        Student student = getStudentById(id);
        student.setStudentCode(updatedStudent.getStudentCode());
        student.setFullName(updatedStudent.getFullName());
        student.setMajor(updatedStudent.getMajor());
        student.setGpa(updatedStudent.getGpa());
        logger.info("Updated student successfully: {}", student);
        return student;
    }

    public void deleteStudent(Long id) {
        Student student = getStudentById(id);
        students.remove(student);
        logger.info("Deleted student successfully with id: {}", id);
    }
}
