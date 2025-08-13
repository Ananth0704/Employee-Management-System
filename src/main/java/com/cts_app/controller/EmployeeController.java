package com.cts_app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cts_app.entity.Employee;
import com.cts_app.services.EmployeeServices;
import com.cts_app.utils.EmployeeEmailService;

@Controller
public class EmployeeController {

	@Autowired
	private EmployeeServices empServ;
	@Autowired
	private EmployeeEmailService emailServ;

	// http://localhost:8080/forms
	@RequestMapping("/forms")
	public String forms() {

		return "forms";
	} 

	// saveemp
	@RequestMapping("/saveemp")
	public String saveemp(Employee emp) {
		empServ.SaveEmployeeData(emp);
		emailServ.employeeEmailService(emp.getEmail(), "Welcome to CTS", "Congratulations! For Clear First Round Successfully");
		return "forms";
	}

	// http://localhost:8080/listalldata
	@RequestMapping("/listalldata")
	public String getAllData(Employee emp, ModelMap model) {
		List<Employee> alldata = empServ.listAllEmpData(emp);
		model.addAttribute("alldata", alldata);
		return "list_all";
	}

	// delete
	@RequestMapping("/delete")
	public String delete(@RequestParam("id") long id, ModelMap model, Employee emp) {
		empServ.deleteOneEmp(id);
		List<Employee> alldata = empServ.listAllEmpData(emp);
		model.addAttribute("alldata", alldata);
		return "list_all";
	}

	// update
	@RequestMapping("/update")
	public String update(@RequestParam("id") long id, ModelMap model) {
		Employee empdata = empServ.updateOneEmp(id);
		model.addAttribute("empdata", empdata);
		return "update_emp";
	}

	// updateemp
	@RequestMapping("/updateemp")
	public String updateemp(Employee emp, Model model) {
		empServ.updateOneEmpInfo(emp);
		List<Employee> alldata = empServ.listAllEmpData(emp);
		model.addAttribute("alldata", alldata);
		return "list_all";
	}

}
