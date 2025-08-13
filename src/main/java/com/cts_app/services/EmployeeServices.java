package com.cts_app.services;

import java.util.List;

import com.cts_app.entity.Employee;

public interface EmployeeServices {
	
	public void SaveEmployeeData(Employee emp);

	public List<Employee> listAllEmpData(Employee emp);

	public void deleteOneEmp(long id);

	public Employee updateOneEmp(long id);

	public void updateOneEmpInfo(Employee emp);


}
