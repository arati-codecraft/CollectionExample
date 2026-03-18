package org.payroll.service;

import java.util.List;

import org.payroll.model.Employee;
import org.payroll.repository.EmployeeRepository;
import org.payroll.repository.EmployeeRepositoryImpl;

public class EmployeeServiceImpl implements EmployeeService

{
    EmployeeRepository empRepo=new EmployeeRepositoryImpl();
	@Override
	public boolean isAddNewEmployee(Employee employee) {
		// TODO Auto-generated method stub
		return empRepo.isAddNewEmplyee(employee);
	}
	@Override
	public List getEmployeeList() {
		// TODO Auto-generated method stub
		return empRepo.getEmployees();
	}

}
