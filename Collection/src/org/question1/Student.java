package org.question1;


public class Student 
{
  private int id;
  private String name;
  private int marks;
  Student(int id,String name,int marks)
  {
	  this.id=id;
	  this.name=name;
	  this.marks=marks;
  }
  public int getid()
  {
	  return id;
  }
  public String getname()
  {
	  return name;
  }
  public int getMarks()
  {
	  return marks;
  }
  
  public String getMarksAvg()
  {
	  if (marks >= 90)
          return "A";
      else if (marks >= 75)
          return "B";
      else if (marks >= 60)
          return "C";
      else
          return "D";
  }
  
}
