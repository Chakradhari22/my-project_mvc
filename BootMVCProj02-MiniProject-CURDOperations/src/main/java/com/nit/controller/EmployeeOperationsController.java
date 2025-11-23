package com.nit.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.nit.model.Employee;
import com.nit.service.IEmployeeMgmtService;

@Controller
public class EmployeeOperationsController 
{
	@Autowired
	private IEmployeeMgmtService empService;
	
	@GetMapping("/")
	public String showHome()
	{
		return "home";
	}
	
	@GetMapping("/report")
	public String showEmployeeReport(Map<String,Object> map)
	{
		Iterable<Employee> itEmps = empService.getAllEmployee();
		map.put("empsList",itEmps);
		return "show_employee_report";
	}
	
	@GetMapping("/emp_add")
	public String showFormForsaveEmployee(@ModelAttribute("emp")Employee em) 
	{
		return "register_employee";
	}
	
	@PostMapping("/emp_add")
	public String saveEmployee(@ModelAttribute("emp")Employee emp,Map<String,Object> map)
	{
		String msg=empService.registerEmployee(emp);
		Iterable<Employee> itEmps = empService.getAllEmployee();
		map.put("resultMsg",msg);
		map.put("empsList",itEmps);
		return "show_employee_report";
		
	}

}
