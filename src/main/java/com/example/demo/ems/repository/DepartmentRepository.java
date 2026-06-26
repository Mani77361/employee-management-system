package com.example.demo.ems.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.ems.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long>{

}
