package com.coursemanagement.controller;

import com.coursemanagement.dto.EnrollmentResponseDTO;
import com.coursemanagement.dto.request.EnrollmentCreateRequest;
import com.coursemanagement.service.StudentEnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class StudentEnrollmentController {
    @Autowired
    private StudentEnrollmentService studentEnrollmentService;

    @GetMapping
    public ResponseEntity<List<EnrollmentResponseDTO>> getAllEnrollments() {
        return ResponseEntity.ok(studentEnrollmentService.findAllEnrollments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EnrollmentResponseDTO> getEnrollmentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentEnrollmentService.findEnrollmentById(id));
    }

    @PostMapping
    public ResponseEntity<EnrollmentResponseDTO> createEnrollment(@RequestBody EnrollmentCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentEnrollmentService.createEnrollment(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEnrollment(@PathVariable Long id) {
        studentEnrollmentService.deleteEnrollment(id);
        return ResponseEntity.noContent().build();
    }
}
