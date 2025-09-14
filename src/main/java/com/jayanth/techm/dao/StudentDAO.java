package com.jayanth.techm.dao;

import java.util.List;

import com.jayanth.techm.model.Student;

public interface StudentDAO {

	public int addStudent(Student student);
	
	public List<Student> getStudents();

}
