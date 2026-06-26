package com.example.demo.ems.service;





import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.demo.ems.dto.EmployeeDto;

public interface EmployeeSrevice {
	
	EmployeeDto saveEmployee(EmployeeDto dto);
	
	EmployeeDto getEmployeeById(Long id);
	
	Page<EmployeeDto> getAllEmployee(Pageable pageable);
	
	EmployeeDto updateEmployeeDto(Long id,EmployeeDto dto);
	
	void deleteEmployee(Long id);
	
	List<EmployeeDto> searchEmployee(String name); 
	

}
