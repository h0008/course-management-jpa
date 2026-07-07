package com.coursemanagement.service;

import com.coursemanagement.dto.StudentResponseDTO;
import com.coursemanagement.dto.request.StudentCreateRequest;
import com.coursemanagement.entity.Student;
import com.coursemanagement.exception.ResourceNotFoundException;
import com.coursemanagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public StudentResponseDTO findStudentById(Long id) {
        Student student = studentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        return mapToResponseDTO(student);
    }

    public List<StudentResponseDTO> findAllStudents() {
        return studentRepository.findAll().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }

    public StudentResponseDTO createStudent(StudentCreateRequest request) {
        Student student = new Student(request.getName(), request.getEmail());
        Student savedStudent = studentRepository.save(student);
        return mapToResponseDTO(savedStudent);
    }

    public StudentResponseDTO updateStudent(Long id, StudentCreateRequest request) {
        Student student = studentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        student.setName(request.getName());
        student.setEmail(request.getEmail());
        Student updatedStudent = studentRepository.save(student);
        return mapToResponseDTO(updatedStudent);
    }

    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        studentRepository.delete(student);
    }

    private StudentResponseDTO mapToResponseDTO(Student student) {
        return new StudentResponseDTO(student.getId(), student.getName(), student.getEmail());
    }
}
