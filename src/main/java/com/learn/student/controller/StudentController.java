package com.learn.student.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.student.entity.Student;
import com.learn.student.repository.StudentRepository;

@RestController
@RequestMapping("/api/v1/students") // Base path for everything: /api/v1/students
public class StudentController {
	
	@Autowired
	private StudentRepository repository;
	
	// 1. GET ALL STUDENTS
	// URL: GET http://localhost:9191/api/v1/students
	@GetMapping
	public List<Student> getAllStudents() {
		// FIX: Removed @RequestBody because GET requests should not contain a payload body
		return repository.findAll();
	}

	// 2. GET STUDENT BY ID
	// URL: GET http://localhost:9191/api/v1/students/1
	@GetMapping("/{id}")
	public Student getStudentById(@PathVariable Integer id) {
		// FIX: Removed duplicate "/students" from path mapping
		return repository.findById(id).orElse(null); 
	}
	
	// 3. CREATE STUDENT
	// URL: POST http://localhost:9191/api/v1/students
	@PostMapping
	public Student createStudent(@RequestBody Student student) {
		return repository.save(student);
	}

	// 4. UPDATE STUDENT
	// URL: PUT http://localhost:9191/api/v1/students/1
	@PutMapping("/{id}")
	public Student updateStudent(@PathVariable Integer id, @RequestBody Student studentDetails) {
		// FIX: Added /{id} path variable to mapping and handle incoming update payload dynamically
		Student existingStudent = repository.findById(id).orElseThrow();
		
		existingStudent.setEmail(studentDetails.getEmail());
		existingStudent.setName(studentDetails.getName());
		existingStudent.setMarks(studentDetails.getMarks());
		
		return repository.save(existingStudent);
	}

	@DeleteMapping("/{id}")
	public String deleteStudentById(@PathVariable Integer id) {
		
		repository.deleteById(id);
		return "Student with ID " + id + " has been successfully deleted.";
	}
}