package org.payroll.service;

import org.payroll.model.Employee;
import java.util.*;
public interface EmployeeService
{
   public boolean isAddNewEmployee(Employee employee);
   public List getEmployeeList();
   
}
