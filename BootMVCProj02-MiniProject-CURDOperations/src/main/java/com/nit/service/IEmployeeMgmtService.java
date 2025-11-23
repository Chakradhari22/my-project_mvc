package com.nit.service;

import com.nit.model.Employee;

public interface IEmployeeMgmtService 
{
	public Iterable<Employee> getAllEmployee();
	public String registerEmployee(Employee emp);
	


}




