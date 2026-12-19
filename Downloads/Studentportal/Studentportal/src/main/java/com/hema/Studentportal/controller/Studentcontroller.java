package com.hema.Studentportal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hema.Studentportal.model.Student;
import com.hema.Studentportal.service.Studentservice;
@CrossOrigin
@RestController
@RequestMapping("/student")
public class Studentcontroller {
	@Autowired
	Studentservice Studentservice;

	@GetMapping("/wel")
	String welcome() {
		return "welcome to spring boot";
	}

	@PostMapping("/ss")
	Student createStudent(@RequestBody Student s) {

		return Studentservice.createStudent(s);

	}
	//http://localhost:9988/student/getStudent/2
	@GetMapping("/getStudent/{sid}")
	Student getStudent(@PathVariable Integer sid) {
		return Studentservice.getStudentById(sid);
	}
	//http://localhost:9988/student/getStudent/fname/Hema
	@GetMapping("/getStudent/fname/{fname}")
	Student getStudent(@PathVariable String fname) {
	    return Studentservice.getStudentByFname(fname);
	}
	//http://localhost:9988/student/getAllStudents
	@GetMapping("/getAllStudents")
	List<Student> getAllStudent(){
		return Studentservice.getAllStudent();
		
	}
	//http://localhost:9988/student/updateStudent/1
	@PutMapping("/updateStudent/{sid}")
	Student updateStudent(@PathVariable Integer sid,
	                      @RequestBody Student s) {
	    return Studentservice.updateStudent(sid, s);
	}
	//http://localhost:9988/student/deleteStudent/4
	@DeleteMapping("/deleteStudent/{sid}")
	Student deleteStudent(@PathVariable Integer sid) {
	    return Studentservice.deleteStudentById(sid);
	}

}
