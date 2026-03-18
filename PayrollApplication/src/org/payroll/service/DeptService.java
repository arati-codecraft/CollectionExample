package org.payroll.service;
import org.payroll.model.*;
import java.util.*;

public interface DeptService 
  {
     public boolean isAddDept(Dept dept);
     public List getAllDepts();
     public boolean  isDeptDelete(Dept dept);
}
