package org.payroll.client;
import java.util.*;

import org.payroll.model.Attendence;
import org.payroll.model.Dept;
import org.payroll.model.Employee;
import org.payroll.service.AttendenceService;
import org.payroll.service.AttendenceServiceImpl;
import org.payroll.service.DeptService;
import org.payroll.service.DeptServiceImpl;
import org.payroll.service.EmployeeService;
import org.payroll.service.EmployeeServiceImpl;

public class ClientApp {
	static DeptService deptService=new DeptServiceImpl();
	static Dept d;
	static EmployeeService empService=new EmployeeServiceImpl();
	static AttendenceService attendService=new AttendenceServiceImpl();
	public static void main(String[] args) {
		Scanner abc=new Scanner(System.in);
		do {
			System.out.println("1.Add New Dept");
			System.out.println("2.View All Dept");
			System.out.println("3.Delete Dept by ID or Name");
			System.out.println("4.Add new Employee");
			System.out.println("5.view employee with its dept name");
			System.out.println("6.view dept wise employee count");
			System.out.println("7.view deptwise employee details");
			System.out.println("8.Maintain attendance");
			System.out.println("9.view all elements");
			System.out.println("Enter your choice:");
			int choice=abc.nextInt();
			switch(choice) {
			case 1:
				System.out.println("Enter Dept Name:");
				String name=abc.next();
				System.out.println("Enter Dept ID:");
				int deptid=abc.nextInt();
				 d=new Dept();
				d.setId(deptid);
				d.setName(name);
				boolean b=deptService.isAddDept(d);
				if(b)
				{
					System.out.println("Dept:Added");
				}
				else
				{
					System.out.println("Dept Already Exists.");
				}
				break;
			case 2:
				List list=deptService.getAllDepts();
				if(list.size()>0)
				{
					for(Object obj:list)
					{
						d=(Dept)obj;
						System.out.println(d.getId()+"\t"+d.getName());
					}
				}
				else
				{
					System.out.println("No dept Present in Collection or temp database.");
				}
				break;
			case 3:
			     abc.nextLine();
				System.out.println("Enter dept name and id");
				name =abc.nextLine();
				int id=abc.nextInt();
				d=new Dept();
				d.setId(id);
				d.setName(name);
				b=deptService.isDeptDelete(d);
				if (b)
				{
					System.out.println("dept delete");
				}
				else
				{
					System.out.println("dept not delete");
				}
				break;
			case 4:
				List deptList=deptService.getAllDepts();
				System.out.println("Display all Department");
				System.out.println("============================");
	            for(Object obj:deptList)
	            {
	             d=(Dept)obj;
	            	System.out.println(d.getId()+"\t"+d.getName());
	            }
	            System.out.println("Enter name id and sal eemployee of new joining");
	            abc.nextLine();
	            name=abc.nextLine();
	            id=abc.nextInt();
	            int sal=abc.nextInt();
	            Employee emp =new Employee(id,name,sal);
	            System.out.println("Enter the deptid for allocate dept");
	            deptid=abc.nextInt();
	            boolean flag=false;
	            for(Object obj:deptList)
	            {
	            	d=(Dept)obj;
	            	if(d.getId()==deptid)
	            	{
	            		emp.setDept(d);
	            		flag=true;
	            		break;
	            	}
	            }
	            if (flag)
	            {
	            	System.out.println(d.getName()+" Dept allocated to employee");
	                 b=empService.isAddNewEmployee(emp);
	                 if(b)
	                 {
	                	 System.out.println("Employee Save Successfully..........");
	                 }
	                 else
	                 {
	                	 System.out.println("Employee not save");
	                 }
	            }
	            else
	            {
	            	System.out.println("Department is not allocated");
	            }
	            break;
			case 5:
				 List empList=empService.getEmployeeList();
				 System.out.println("Employee details with its dept");
				 System.out.println("==================================");
				 for(Object obj:empList)
				 {
					 Employee e=(Employee)obj;
					 System.out.println(e.getId()+"\t"+e.getName()+"\t"+e.getSal() +"\t"+d.getName());
				 }
				 System.out.println("==================================");

				break;
			case 6:
				deptList=deptService.getAllDepts();
				empList=empService.getEmployeeList();
				for(Object obj:deptList)
				{
					d=(Dept)obj;
					int count=0;
					for(Object obj1:empList)
					{
						Employee e=(Employee)obj1;
						Dept d1=e.getDept();
						if(d.getName().equals(d1.getName()))
						{
							++count;
						}
					}
					System.out.println(d.getName()+"======================"+count);
				}
				break;
			case 7:
				deptList=deptService.getAllDepts();
				empList=empService.getEmployeeList();
				for(Object obj:deptList)
				{
					d=(Dept)obj;
					System.out.println(d.getName());
					System.out.println("=====================");
					int count=0;
					for(Object obj1:empList)
					{
						Employee e=(Employee)obj1;
						Dept d1=e.getDept();
						if(d.getName().equals(d1.getName()))
						{
							System.out.println(e.getId()+"\t"+e.getName()+"\t"+e.getSal());
						}
					}
					System.out.println("======================");
				}
				break;
			case 8:
				System.out.println("Show all Employee");
				empList=empService.getEmployeeList();
				for(Object obj:empList) {
					Employee e=(Employee)obj;
					System.out.println(d.getId()+"\t"+e.getName());
				}
				System.out.println("Enter id of employee for attendance");
				int empid=abc.nextInt();
				System.out.println("Enter in time");
				Date d1=new Date();
				System.out.println("Enter out time");
				Date d2=new Date();
				Attendence attend=new Attendence();
				for(Object obj:empList) {
					Employee e=(Employee)obj;
					if(e.getId()==empid) {
						attend.setEmployee(e);
						break;
					}
				}
				attend.setInTime(d1);
				attend.setOutTime(d2);
				if(d1==null || d2==null) {
					attend.setStatus(false);
				}
				else {
					attend.setStatus(true);
				}
				b=attendService.isMarkAttendence(attend);
				if(b) {
					System.out.println("Attendance marked in application");
				}
				else {
					System.out.println("Attendance not marked in application");
				}
				break;
			case 9:
				List attendList=attendService.getAllAttendence();
				System.out.println("ENAME\tEID\tEDEPT\tINTIME\tOTIME\tSTATUS");
				for(Object obj:attendList) {
					Attendence aobj=(Attendence)obj;
					Date inTime=aobj.getInTime();
					Date oTime=aobj.getOutTime();
					boolean status=aobj.isStatus();
					Employee e=aobj.getEmployee();
					Dept d=e.getDept();
					System.out.println(e.getName()+"\t"+e.getId()+"\t"+d.getName()+"\t"+inTime+"\t"+oTime+"\t"+status);
				}
				break;
				default:
					System.out.println("Wrong Choice");
			}
		}while(true);
		
	}

}