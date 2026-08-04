package com.college.sms.service.impl;

import com.college.sms.dto.PageResponse;
import com.college.sms.dto.StudentRequest;
import com.college.sms.entity.Student;
import com.college.sms.exception.ResourceNotFoundException;
import com.college.sms.repository.StudentRepository;
import com.college.sms.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    @Transactional
    public Student addStudent(StudentRequest request) {
        Student student = Student.builder()
                .name(request.getName())
                .age(request.getAge())
                .gender(request.getGender())
                .course(request.getCourse())
                .branch(request.getBranch())
                .email(request.getEmail())
                .mobileNumber(request.getMobileNumber())
                .address(request.getAddress())
                .build();
        return studentRepository.save(student);
    }

    @Override
    public Student getStudentById(Long id) {
        return findOrThrow(id);
    }

    @Override
    @Transactional
    public Student updateStudent(Long id, StudentRequest request) {
        Student student = findOrThrow(id);
        student.setName(request.getName());
        student.setAge(request.getAge());
        student.setGender(request.getGender());
        student.setCourse(request.getCourse());
        student.setBranch(request.getBranch());
        student.setEmail(request.getEmail());
        student.setMobileNumber(request.getMobileNumber());
        student.setAddress(request.getAddress());
        return studentRepository.save(student);
    }

    @Override
    @Transactional
    public void deleteStudent(Long id) {
        Student student = findOrThrow(id);
        studentRepository.delete(student);
    }

    @Override
    public PageResponse<Student> search(String name, String course, String branch,
                                         int page, int size, String sortBy, String direction) {
        Sort sort = Sort.by(direction.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC, sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Student> result = studentRepository.search(blankToNull(name), blankToNull(course), blankToNull(branch), pageable);
        return PageResponse.fromPage(result);
    }

    private String blankToNull(String value) {
        return (value == null || value.isBlank()) ? null : value;
    }

    private Student findOrThrow(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }
}
