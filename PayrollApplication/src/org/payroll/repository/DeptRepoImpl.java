package org.payroll.repository;

import java.util.*;
import java.util.List;

import org.payroll.model.Dept;
import org.payroll.model.Employee;

public class DeptRepoImpl implements DeptRepository {
	private List deptList = new ArrayList();

	@Override
	public boolean isAddDept(Dept dept) {
		// TODO Auto-generated method stub
		/*boolean result=this.isDeptExist(dept);
		if(result)
		{
			return false;
		}
		else
		{
		return deptList.add(dept);
		}*/
		return this.isDeptExist(dept)? false :deptList.add(dept);
	}
	public List getAllDepts()
	{
		return deptList;
	}
	private boolean isDeptExist(Dept dept)
	{
		boolean flag=false;
		for(Object obj:deptList)
		{
			Dept d=(Dept)obj;
			String sname=d.getName();
			String deptName=dept.getName();
			if(d.getName().equals(dept.getName()) || d.getId()==dept.getId())
			{
				flag=true;
				break;
			}
		}
		return flag;
	}
	public boolean  isDeptDelete(Dept dept)
	{
		Iterator i=deptList.iterator();
		boolean flag=false;
		while(i.hasNext())
		{
			Dept d=(Dept)i.next();
			if (d.getName().equals(dept.getName())||d.getId()==dept.getId())
			{
				i.remove();
				flag=true;
			}
			
		}return flag;
		
				
	}

}