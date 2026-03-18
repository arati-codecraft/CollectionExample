package org.payroll.service;

import java.util.*;
import java.util.List;

import org.payroll.model.Dept;
import org.payroll.model.Employee;
import org.payroll.repository.DeptRepoImpl;
import org.payroll.repository.DeptRepository;

public class DeptServiceImpl implements DeptService{
	DeptRepository deptRepo=new DeptRepoImpl();
	@Override
	public boolean isAddDept(Dept dept) {
		// TODO Auto-generated method stub
		return deptRepo.isAddDept(dept);
	}
	public List getAllDepts()
	{
		return deptRepo.getAllDepts();
	}

	public boolean  isDeptDelete(Dept dept)
	{
		return ( deptRepo).isDeptDelete(dept);
	}
	
}