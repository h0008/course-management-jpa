package com.coursemanagement.controller;

import com.coursemanagement.dto.InstructorResponseDTO;
import com.coursemanagement.dto.request.InstructorCreateRequest;
import com.coursemanagement.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {
    @Autowired
    private InstructorService instructorService;

    @GetMapping
    public ResponseEntity<List<InstructorResponseDTO>> getAllInstructors() {
        return ResponseEntity.ok(instructorService.findAllInstructors());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InstructorResponseDTO> getInstructorById(@PathVariable Long id) {
        return ResponseEntity.ok(instructorService.findInstructorById(id));
    }

    @PostMapping
    public ResponseEntity<InstructorResponseDTO> createInstructor(@RequestBody InstructorCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(instructorService.createInstructor(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InstructorResponseDTO> updateInstructor(@PathVariable Long id, @RequestBody InstructorCreateRequest request) {
        return ResponseEntity.ok(instructorService.updateInstructor(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstructor(@PathVariable Long id) {
        instructorService.deleteInstructor(id);
        return ResponseEntity.noContent().build();
    }
}
