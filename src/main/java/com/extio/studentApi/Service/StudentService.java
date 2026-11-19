
package com.extio.studentApi.Service;

import com.extio.studentApi.DTO.StudentRequest;
import com.extio.studentApi.DTO.StudentResponse;
import com.extio.studentApi.Entity.Student;
import com.extio.studentApi.ExceptionHandling.EmailAlreadyExistsException;
import com.extio.studentApi.ExceptionHandling.StudentNotFoundException;
import com.extio.studentApi.Repository.StudentRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Get all students
    public List<StudentResponse> getAllStudents() {

        return studentRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Get student by ID
    public StudentResponse getStudentById(UUID id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found"));

        return convertToResponse(student);
    }

    // Create student
    public  StudentResponse createStudent(StudentRequest request) {

        if (studentRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException(
                    "Email already registered: " + request.getEmail()
            );
        }
        Student student = new Student();

        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setCourse(request.getCourse());
        student.setEnrolled_at(LocalDateTime.now());

        Student savedStudent = studentRepository.save(student);

        return convertToResponse(savedStudent);
    }

    // Update student
    public StudentResponse updateStudent(
            UUID id, StudentRequest request) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with ID: "+ id));

        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setCourse(request.getCourse());

        Student updatedStudent = studentRepository.save(student);

        return convertToResponse(updatedStudent);
    }

    // Delete student by ID
    public void deleteStudent(UUID id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with ID:"+ id));

        studentRepository.delete(student);
    }

    // Convert Entity to Response DTO
    private StudentResponse convertToResponse(Student student) {

        return new StudentResponse(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getCourse(),
                student.getEnrolled_at()
        );
    }
}
