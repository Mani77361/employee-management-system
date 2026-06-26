package com.example.demo.ems.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.ems.dto.EmployeeDto;
import com.example.demo.ems.entity.Employee;
import com.example.demo.ems.serviceimpl.EmployeeServiceImpl;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class EmployeeController {

 //   private final EmployeeRepository employeeRepository;

	private final EmployeeServiceImpl service;
	
	@PreAuthorize("hasRole('Admin')")
	@PostMapping
	@Operation(summary = "create Employee")
	public ResponseEntity<EmployeeDto> saveEmployee(@Valid @RequestBody EmployeeDto dto){
		
		return ResponseEntity.ok(service.saveEmployee(dto));
	}
	
	@PreAuthorize("hasRole('Admin')")
	@Operation(summary = "GET EMPLOYEE BY ID")
	@GetMapping("/{id}")
	public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable Long id){
		
		return ResponseEntity.ok(service.getEmployeeById(id));
	}
	@PreAuthorize("hasRole('Admin')")
	@GetMapping
	@Operation(summary = "GET ALL EMPLOYEES") 
	public ResponseEntity<Page<EmployeeDto>> getAllEmployee(
														@RequestParam(defaultValue = "0") int page,
														@RequestParam(defaultValue = "5") int size,
														@RequestParam(defaultValue = "id") String sortBy){
		Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
		
		return ResponseEntity.ok(service.getAllEmployee(pageable));
		
	}
	@PreAuthorize("hasRole('Admin')")
	@Operation(summary = "UPDATE EMPLOYEE BY ID")
	@PutMapping("/{id}")
	public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable Long id,@Valid @RequestBody EmployeeDto dto){
		
		return ResponseEntity.ok(service.updateEmployeeDto(id, dto));
	}
	@PreAuthorize("hasRole('Admin')")
	@Operation(summary = "Delted Employee By Id")
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable Long id){
		
		service.deleteEmployee(id);
		return ResponseEntity.ok("Employee DELETED Succesfully");  
	}
	@PreAuthorize("hasrole('Admin')")
	@GetMapping("/search")
	public ResponseEntity<List<EmployeeDto>> searechEmployee(@RequestParam String name){
		return ResponseEntity.ok(service.searchEmployee(name));
	}
	
	
	
	
}
