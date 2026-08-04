package com.college.sms.service;

import com.college.sms.dto.PageResponse;
import com.college.sms.dto.StudentRequest;
import com.college.sms.entity.Student;

public interface StudentService {
    Student addStudent(StudentRequest request);
    Student getStudentById(Long id);
    Student updateStudent(Long id, StudentRequest request);
    void deleteStudent(Long id);
    PageResponse<Student> search(String name, String course, String branch,
                                  int page, int size, String sortBy, String direction);
}
