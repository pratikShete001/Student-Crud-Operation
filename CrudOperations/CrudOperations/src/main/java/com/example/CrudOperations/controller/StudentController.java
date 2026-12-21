package com.example.CrudOperations.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.CrudOperations.entity.Student;
import com.example.CrudOperations.service.StudentService;
@RestController
@RequestMapping("/api/students")
public class StudentController {
	
	private StudentService studentService;
	
	public  StudentController(StudentService studentService) {
		this.studentService = studentService;
	}
	
	@PostMapping
	public ResponseEntity<Student> createStudent(@RequestBody Student student) {
		Student createdStudent = studentService.createStudent(student);
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body(createdStudent);
	}
	
	@GetMapping("/get")
	public ResponseEntity<Student> getStudent(@RequestParam Long id){
		Student studentResp = studentService.getStudent(id);
		
		if(studentResp == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
			// return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(studentResp);
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<Student>> getAllStudents(@PathVariable Long id){
		List<Student> studentList = studentService.getAllStudent();
		
		if(studentList.isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(studentList);
	}
	
	@PutMapping("/update")
	public ResponseEntity<Student> updateStudent(@RequestParam Long id,@RequestBody Student studentReq){
		Student studentResp = studentService.updateStudent(id,studentReq);
		
		if(studentResp == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
			// return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(studentResp);
	}
	
	@DeleteMapping("/delete")
	public ResponseEntity<String> deleteStudent(@RequestParam Long id) {
		Boolean isDeleted = studentService.deleteStudent(id);
		if(!isDeleted) {
			return  ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok("Record Deleted");
	}
	
	@PatchMapping("/delete-soft")
	public ResponseEntity<String> deleteStudentSofty(@RequestParam Long id){
		Boolean isDeleted = studentService.deleteStudentSoftly(id);
		
		if(!isDeleted) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok("Record Deleted");
	}
}



























