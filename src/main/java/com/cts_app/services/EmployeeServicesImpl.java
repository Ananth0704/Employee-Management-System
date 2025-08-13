package com.cts_app.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts_app.entity.Employee;
import com.cts_app.repository.EmployeeRepository;

@Service
public class EmployeeServicesImpl implements EmployeeServices {

	@Autowired
	private EmployeeRepository Employeerepo;

	@Override
	public void SaveEmployeeData(Employee emp) {
		Employeerepo.save(emp);

	}

	@Override
	public List<Employee> listAllEmpData(Employee emp) {
		List<Employee> alldata = Employeerepo.findAll();
		return alldata;
	}

	@Override
	public void deleteOneEmp(long id) {
		Employeerepo.deleteById(id);
	}

	@Override
	public Employee updateOneEmp(long id) {
		Optional<Employee> oneemp = Employeerepo.findById(id);
		Employee empdata = oneemp.get();
		return empdata;
	}

	@Override
	public void updateOneEmpInfo(Employee emp) {
		Employeerepo.save(emp);
	}

}
