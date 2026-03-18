package org.payroll.repository;

import java.util.List;

import org.payroll.model.Dept;
import org.payroll.model.Employee;

public interface DeptRepository {
	public boolean isAddDept(Dept dept);
	public List getAllDepts();
    public boolean isDeptDelete(Dept dept);

}
