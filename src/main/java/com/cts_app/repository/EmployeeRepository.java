package com.cts_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cts_app.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
