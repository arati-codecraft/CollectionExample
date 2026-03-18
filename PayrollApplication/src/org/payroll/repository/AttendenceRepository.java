package org.payroll.repository;

import java.util.List;

import org.payroll.model.Attendence;

public interface AttendenceRepository {
	public boolean isMarkAttendence(Attendence attend);
	public List getAllAttendence();
}