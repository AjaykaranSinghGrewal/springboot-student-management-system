package net.java.sms.mapper;

import net.java.sms.dto.StudentDto;
import net.java.sms.entity.Student;

//mapper classes are used to keep common logic to convert studentDto to student entity & vice versa

public class StudentMapper {
	
	//we've created a studentDto object after passing id, firstname, lastname, email from student entity
	public static StudentDto mapToStudentDto(Student student) {
		StudentDto studentDto = new StudentDto(
					student.getId(),
					student.getFirstName(),
					student.getLastName(),
					student.getEmail()
				);
		return studentDto;
	}
	
	
	//we've created a student entity object after passing id, firstname, lastname, email from studentDto
		public static Student mapToStudent(StudentDto studentDto) {
			Student student = new Student(
						studentDto.getId(),
						studentDto.getFirstName(),
						studentDto.getLastName(),
						studentDto.getEmail()
					);
			return student;
		}

}
