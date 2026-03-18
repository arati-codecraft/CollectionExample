package org.payroll.repository;
import java.util.*;
import org.payroll.model.Employee;

public class EmployeeRepositoryImpl implements EmployeeRepository{
    List empList=new ArrayList();
	@Override
	public boolean isAddNewEmplyee(Employee employee) {
		// TODO Auto-generated method stub
		return empList.add(employee);
	}
	@Override
	public List getEmployees() {
		// TODO Auto-generated method stub
		return empList;
	}

}
