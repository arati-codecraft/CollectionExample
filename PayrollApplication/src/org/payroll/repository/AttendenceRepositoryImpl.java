package org.payroll.repository;
import java.util.*;
import org.payroll.model.Attendence;

public class AttendenceRepositoryImpl implements AttendenceRepository {
	List attendanceList=new ArrayList();
	@Override
	public boolean isMarkAttendence(Attendence attend) {
		return attendanceList.add(attend);
	}
	public  List getAllAttendence(){
		return attendanceList;
	}
}