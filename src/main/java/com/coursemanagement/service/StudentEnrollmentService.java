package com.coursemanagement.service;

import com.coursemanagement.dto.EnrollmentResponseDTO;
import com.coursemanagement.dto.request.EnrollmentCreateRequest;
import com.coursemanagement.entity.Course;
import com.coursemanagement.entity.Student;
import com.coursemanagement.entity.StudentEnrollment;
import com.coursemanagement.exception.ResourceNotFoundException;
import com.coursemanagement.repository.CourseRepository;
import com.coursemanagement.repository.StudentEnrollmentRepository;
import com.coursemanagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentEnrollmentService {
    @Autowired
    private StudentEnrollmentRepository enrollmentRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    public EnrollmentResponseDTO findEnrollmentById(Long id) {
        StudentEnrollment enrollment = enrollmentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found with id: " + id));
        return mapToResponseDTO(enrollment);
    }

    public List<EnrollmentResponseDTO> findAllEnrollments() {
        return enrollmentRepository.findAll().stream()
            .map(this::mapToResponseDTO)
            .collect(Collectors.toList());
    }

    public EnrollmentResponseDTO createEnrollment(EnrollmentCreateRequest request) {
        Student student = studentRepository.findById(request.getStudentId())
            .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + request.getStudentId()));
        
        Course course = courseRepository.findById(request.getCourseId())
            .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + request.getCourseId()));
        
        StudentEnrollment enrollment = new StudentEnrollment(student, course);
        StudentEnrollment savedEnrollment = enrollmentRepository.save(enrollment);
        return mapToResponseDTO(savedEnrollment);
    }

    public void deleteEnrollment(Long id) {
        StudentEnrollment enrollment = enrollmentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found with id: " + id));
        enrollmentRepository.delete(enrollment);
    }

    private EnrollmentResponseDTO mapToResponseDTO(StudentEnrollment enrollment) {
        return new EnrollmentResponseDTO(enrollment.getId(), enrollment.getStudent().getId(), enrollment.getCourse().getId());
    }
}
