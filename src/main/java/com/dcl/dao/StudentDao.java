package com.dcl.dao;

import java.util.List;

import com.dcl.dto.Student;

public interface StudentDao {
	public boolean insertStudent(Student s);

	public boolean updateStudent(Student s);

	public boolean deleteStudent(Student s);

	public Student getStudent(long phone, String password);

	public Student getStudent(String email, long phone);

	public List<Student> getStudent();
}
