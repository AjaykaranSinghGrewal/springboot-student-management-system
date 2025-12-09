package net.java.sms.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import jakarta.validation.Valid;
import net.java.sms.dto.StudentDto;
import net.java.sms.entity.Student;
import net.java.sms.mapper.StudentMapper;
import net.java.sms.repository.StudentRepository;
import net.java.sms.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService{
	
	private StudentRepository studentRepository;

	public StudentServiceImpl(StudentRepository studentRepository) {
		super();
		this.studentRepository = studentRepository;
	}



	@Override
	public List<StudentDto> getAllStudents() {
		// TODO Auto-generated method stub
		List<Student> students = studentRepository.findAll();
		List<StudentDto> studentDtos = students.stream()
				.map(student -> StudentMapper.mapToStudentDto(student))
				.collect(Collectors.toList());
		return studentDtos;
	}



	@Override
	public void createStudent(StudentDto studentDto) {
		// TODO Auto-generated method stub
		Student student = StudentMapper.mapToStudent(studentDto);
		studentRepository.save(student);
		
	}
	
	@Override
	public StudentDto getStudentById(Long studentId) {
		// TODO Auto-generated method stub
		Student student = studentRepository.findById(studentId).get();
		StudentDto studentDto = StudentMapper.mapToStudentDto(student);
		return studentDto;
	}



	@Override
	public void updateStudent(@Valid StudentDto studentDto) {
		// TODO Auto-generated method stub
		studentRepository.save(StudentMapper.mapToStudent(studentDto));
	}



	@Override
	public void deleteStudent(Long studentId) {
		// TODO Auto-generated method stub
		studentRepository.deleteById(studentId);
	}

}
