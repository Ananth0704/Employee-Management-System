package com.cts_app.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts_app.entity.Employee;
import com.cts_app.repository.EmployeeRepository;

@RestController
@RequestMapping("/api/v1")
public class EmployeeRestController {
	@Autowired
	private EmployeeRepository Employeerepo;
	@GetMapping("/listallapi")
	//http://localhost:8080/api/v1/listallapi
	public List<Employee> getalldataapi(Employee emp){
		List<Employee> alldata = Employeerepo.findAll();
		return alldata;
		
	}
	
	//http://localhost:8080/api/v1/saveempapi
	@PostMapping("/saveempapi")
	public void saveempapi(@RequestBody Employee emp) {
		Employeerepo.save(emp);
	}
	
	//http://localhost:8080/api/v1/updateempapi
	@PutMapping("/updateempapi")
	public void updateempapi(@RequestBody Employee emp) {
		Employeerepo.save(emp);
	}
	

}
