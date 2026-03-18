package org.payroll.service;

import java.util.List;

import org.payroll.model.Attendence;

public interface AttendenceService {
	public boolean isMarkAttendence(Attendence attend);
	public List getAllAttendence();
}