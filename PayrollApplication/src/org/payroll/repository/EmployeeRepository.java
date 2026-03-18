package org.payroll.repository;

import org.payroll.model.Employee;
import java.util.*;

public interface EmployeeRepository 
{
   public boolean isAddNewEmplyee(Employee employee);
   public List getEmployees();
}
