package net.java.sms.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.validation.Valid;
import net.java.sms.dto.StudentDto;
import net.java.sms.service.StudentService;

@Controller
public class StudentController {

	private StudentService studentService;

	public StudentController(StudentService studentService) {
		super();
		this.studentService = studentService;
	}
	
	
	
	//handler method to handle list student request
	@GetMapping("/students")
	public String listStudent(Model model) {
		List<StudentDto> students = studentService.getAllStudents();
		//we need to store list of students in a model
		model.addAttribute("students", students);
		return "students";
	}
	
	
	//handler method to handle new student request
	@GetMapping("/students/newStudent")
	public String newStudent(Model model) {
		//student model object to store student form data
		StudentDto studentDto = new StudentDto();
		model.addAttribute("newStudent", studentDto);
		return "create_student";
	}
	
	//handler method to handle save student form submit request
	@PostMapping("/students")
	//@ModelAttribute("newStudent") we're referring from html form
	public String saveStudent(@Valid @ModelAttribute("newStudent") StudentDto newStudent) {
		//save student to database
		studentService.createStudent(newStudent);
		//return back to students screen
		return "redirect:/students";
		
	}
	
	//handler method to handle edit student request. populates student data from the database to fields in edit_student page
	@GetMapping("/students/{studentId}/edit")
	public String editStudent(@PathVariable("studentId") Long id, Model model) {
		StudentDto studentDto = studentService.getStudentById(id);
		model.addAttribute("editedStudent", studentDto);
		return "edit_student";
	}
	
	//handler method to handle edit student form submit request
	@PostMapping("/students/{studentId}")
	public String updateStudent(@PathVariable ("studentId") Long studentId,
								@Valid @ModelAttribute("editedStudent") StudentDto studentDto,
								BindingResult result,
								Model model) {
		if(result.hasErrors()) {
			model.addAttribute("editedStudent", studentDto);
			return "edit_student";
		}
		studentDto.setId(studentId);
		studentService.updateStudent(studentDto);
		return "redirect:/students";
	}
	
	//handler method to handle delete student request
	@GetMapping("/students/{studentId}/delete")
	public String deleteStudent(@PathVariable ("studentId") Long studentId) {
		studentService.deleteStudent(studentId);
		return "redirect:/students";
	}
}
