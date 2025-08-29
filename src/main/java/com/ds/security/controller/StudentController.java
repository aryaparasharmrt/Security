package com.ds.security.controller;

import java.net.http.HttpResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ds.security.entity.Student;

@RestController
@RequestMapping("/api")
public class StudentController {
	
	
	
	@PostMapping("/create-student")
	public ResponseEntity<String> createStudent(@RequestBody Student student) {	
		System.out.println("Coltroller Callled...");
		return new ResponseEntity<String>("Student added to DB", HttpStatus.OK);
	}
	
	
}
