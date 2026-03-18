package org.payroll.model;

public class Employee
{
 private int id;
 public String name;
 private int sal;
 private Dept dept;
 public Employee()
 {
	 
 }
 public Employee (int id,String name,int sal)
 {
	 this.id=id;
	 this.name=name;
	 this.sal=sal;
 }
 public Dept getDept() {
	return dept;
}
 public void setDept(Dept dept) {
	this.dept = dept;
 }
 public int getId() {
	return id;
 }
 public void setId(int id) {
	this.id = id;
 }
 public String getName() {
	return name;
 }
 public void setName(String name) {
	this.name = name;
 }
 public int getSal() {
	return sal;
 }
 public void setSal(int sal) {
	this.sal = sal;
 }
 
}
