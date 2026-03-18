package org.payroll.service;

import java.util.List;

import org.payroll.model.Attendence;
import org.payroll.repository.AttendenceRepository;
import org.payroll.repository.AttendenceRepositoryImpl;

public class AttendenceServiceImpl implements AttendenceService{
	AttendenceRepository attendRepo=new AttendenceRepositoryImpl();
	@Override
	public boolean isMarkAttendence(Attendence attend) {
		return attendRepo.isMarkAttendence(attend);
	}
	@Override
	public List getAllAttendence() {
		return attendRepo.getAllAttendence();
	}

}