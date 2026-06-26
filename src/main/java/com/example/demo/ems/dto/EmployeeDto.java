package com.example.demo.ems.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {
	
	private Long id;
	
	@NotBlank(message = "Name Must be Required")
	private String name;
	@Email(message = "Invalid Email Format")
	@NotBlank(message = "email must be required")
	private String email;
	@NotNull(message = "Department id Required")
	private Long departmentId;
	
	private String departmentName;
	
	
	@Min(value = 5000 , message = "salary must be atleast 5000")
	@NotNull
	@Positive
	private Double salary;
	
	private String role;

}
