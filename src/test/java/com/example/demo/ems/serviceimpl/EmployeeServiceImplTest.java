package com.example.demo.ems.serviceimpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.demo.ems.dto.EmployeeDto;
import com.example.demo.ems.entity.Department;
import com.example.demo.ems.entity.Employee;
import com.example.demo.ems.entity.Role;
import com.example.demo.ems.repository.DepartmentRepository;
import com.example.demo.ems.repository.EmployeeRepository;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceImplTest {
	@Mock
	private EmployeeRepository repository;

	@Mock
	private DepartmentRepository departmentRepository;

	@InjectMocks
	private EmployeeServiceImpl service;

	@Test
	void testSaveEmployee() {
		EmployeeDto dto = new EmployeeDto();
		dto.setName("Mani");
		dto.setEmail("mani@gmail.com");
		dto.setDepartmentId(1L);
		dto.setSalary(20000.0);
		dto.setRole("Admin");

		Department department = new Department();

		department.setId(1L);
		department.setDepartmentName("IT");

		Employee employee = new Employee();

		employee.setId(1L);
		employee.setName("Mani");
		employee.setEmail("mani@gmail.com");
		employee.setDepartment(department);
		employee.setSalary(20000.0);
		employee.setRole(Role.Admin);

		when(departmentRepository.findById(1L)).thenReturn(java.util.Optional.of(department));

		when(repository.save(org.mockito.ArgumentMatchers.any(Employee.class))).thenReturn(employee);

		EmployeeDto result = service.saveEmployee(dto);

		assertEquals("Mani", result.getName());

	}
	// ================ GET BY ID ===================

	@Test
	void getEmployeeByIdTest() {

		Department department = new Department(1L, "IT", null);

		Employee employee = new Employee(1L, "Mani", "mani@gmail.com", department, 20000.0, Role.Admin);

		when(repository.findById(1L)).thenReturn(Optional.of(employee));

		EmployeeDto dto = service.getEmployeeById(1L);

		assertEquals("Mani", dto.getName());

		verify(repository, times(1)).findById(1L);

	}

	// ================ DELETE ===================

	@Test
	void deleteEmployeeTest() {

		Department department = new Department(1L, "IT", null);

		Employee employee = new Employee(1L, "Mani", "mani@gmail.com", department, 20000.0, Role.Admin);

		when(repository.findById(1L)).thenReturn(Optional.of(employee));

		service.deleteEmployee(1L);

		verify(repository, times(1)).delete(employee);

	}

	// ================ SEARCH ===================

	@Test
	void searchEmployeeTest() {

		Department department = new Department(1L, "IT", null);

		Employee employee = new Employee(1L, "Mani", "mani@gmail.com", department, 20000.0, Role.Admin);

		when(repository.findByNameContainingIgnoreCase("mani")).thenReturn(Arrays.asList(employee));

		List<EmployeeDto> result = service.searchEmployee("mani");

		assertEquals(1, result.size());

		assertEquals("Mani", result.get(0).getName());

	}

}
