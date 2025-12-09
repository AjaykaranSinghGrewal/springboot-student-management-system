package net.java.sms.service;

import java.util.List;

import jakarta.validation.Valid;
import net.java.sms.dto.StudentDto;

public interface StudentService {

	List<StudentDto> getAllStudents();

	void createStudent(StudentDto studentDto);

	StudentDto getStudentById(Long id);

	void updateStudent(@Valid StudentDto studentDto);

	void deleteStudent(Long studentId);
}
