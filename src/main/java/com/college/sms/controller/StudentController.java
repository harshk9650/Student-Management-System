package com.college.sms.controller;

import com.college.sms.dto.ApiResponse;
import com.college.sms.dto.PageResponse;
import com.college.sms.dto.StudentRequest;
import com.college.sms.entity.Student;
import com.college.sms.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Full CRUD + search/filter/pagination/sorting module for the sample entity (Student).
 * Any authenticated user (USER or ADMIN) may use these endpoints.
 */
@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<ApiResponse<Student>> addStudent(@Valid @RequestBody StudentRequest request) {
        Student saved = studentService.addStudent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("Student added successfully", saved));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Student>> getStudent(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success("Student fetched successfully", studentService.getStudentById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Student>> updateStudent(@PathVariable Long id,
                                                                @Valid @RequestBody StudentRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Student updated successfully", studentService.updateStudent(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok(ApiResponse.success("Student deleted successfully", null));
    }

    /**
     * Combined search + filter + pagination + sorting endpoint.
     * Example: GET /api/students?name=raj&course=btech&page=0&size=10&sortBy=name&direction=asc
     */
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<Student>>> searchStudents(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String course,
            @RequestParam(required = false) String branch,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        PageResponse<Student> result = studentService.search(name, course, branch, page, size, sortBy, direction);
        return ResponseEntity.ok(ApiResponse.success("Students fetched successfully", result));
    }
}
