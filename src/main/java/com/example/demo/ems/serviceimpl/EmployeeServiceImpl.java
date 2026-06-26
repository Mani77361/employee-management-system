package com.example.demo.ems.serviceimpl;





import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.ems.dto.EmployeeDto;
import com.example.demo.ems.entity.Employee;
import com.example.demo.ems.entity.Role;
import com.example.demo.ems.exception.ResourceNotFoundException;
import com.example.demo.ems.repository.DepartmentRepository;
import com.example.demo.ems.entity.Department;
import com.example.demo.ems.repository.EmployeeRepository;
import com.example.demo.ems.service.EmployeeSrevice;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeSrevice {
	private final DepartmentRepository departmentRepository;
	
	private final EmployeeRepository repository;

	@Override
	public EmployeeDto saveEmployee(EmployeeDto dto) {
		Employee employee= convertToEntity(dto);
		
		Employee saved = repository.save(employee);
		
		return convertToDto(saved);
	}
	@Override
	public Page<EmployeeDto> getAllEmployee(Pageable pageable) {
		Page<Employee> employees = repository.findAll(pageable);
		
		return employees.map(this::convertToDto);	}


	@Override
	public EmployeeDto getEmployeeById(Long id) {
		Employee employee = repository.findById(id)
							.orElseThrow(() -> new ResourceNotFoundException("Employee Not Found With Id :"+ id));
		return convertToDto(employee);
	}



	@Override
	public EmployeeDto updateEmployeeDto(Long id, EmployeeDto dto) {
		Employee employee= repository.findById(id)
							.orElseThrow(() -> new ResourceNotFoundException("Employee Not Found"));
		employee.setName(dto.getName());
		employee.setEmail(dto.getEmail());
	//	employee.setDepartment	(dto.());
		Department department =departmentRepository
								.findById(
								dto.getDepartmentId())
								.orElseThrow(
											()-> new ResourceNotFoundException("Department Not Found"));

				employee.setDepartment(department);

		employee.setSalary(dto.getSalary());
		
		employee.setRole(Role.valueOf(dto.getRole()));
		
		Employee updated = repository.save(employee);
		
		return convertToDto(updated);
	}

	@Override
	public void deleteEmployee(Long id) {
		Employee employee = repository.findById(id)
									.orElseThrow(()-> new ResourceNotFoundException("EMployee Not Found"));
						repository.delete(employee);
		
	}

	private EmployeeDto convertToDto(Employee employee) {
		EmployeeDto dto = new EmployeeDto();
		
		dto.setId(employee.getId());
		dto.setName(employee.getName());
		dto.setEmail(employee.getEmail());
		//dto.setDepartment(employee.getDepartment());
		dto.setDepartmentId(employee.getDepartment().getId());
		dto.setDepartmentName(employee.getDepartment().getDepartmentName());
		dto.setSalary(employee.getSalary());
		
		dto.setRole(employee.getRole().name());
		
		
		return dto;
	}

	private Employee convertToEntity(EmployeeDto dto) {
		Employee employee = new Employee();
		
		employee.setId(dto.getId());
		employee.setName(dto.getName());
		employee.setEmail(dto.getEmail());
		//employee.setDepartment(dto.getDepartment());
		Department department=departmentRepository
								.findById(
											dto.getDepartmentId())
								
								.orElseThrow (
										() -> new ResourceNotFoundException("Department Not Found Exception"));
						employee.setDepartment(department);
		
		employee.setSalary(dto.getSalary());
		
				
			employee.setRole(
								Role.valueOf	(dto.getRole())
					);
		
			return employee;
		}
	@Override
	public List<EmployeeDto> searchEmployee(String name) {
	List<Employee> employees = repository.findByNameContainingIgnoreCase(name);
			
			return employees.stream()
					.map(this:: convertToDto)
					.toList();
	}
	
	
	
	



	
	

}
