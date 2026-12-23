package com.dcl.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.dcl.connect.Connect;
import com.dcl.dto.Student;

public class StudentDaoImp implements StudentDao {

	Connection con = null;

	public StudentDaoImp() {
		con = Connect.getConnect();
	}

	@Override
	public boolean insertStudent(Student s) {

		int res = 0;

		String query = "insert into student values(0,?,?,?,?,?,?,sysdate())";

		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, s.getSname());
			ps.setLong(2, s.getPhone());
			ps.setString(3, s.getEmail());
			ps.setString(4, s.getBranch());
			ps.setString(5, s.getLocation());
			ps.setString(6, s.getPassword());

			res = ps.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		// FIX: was "res < 0", which made every successful insert look like a failure
		return res > 0;
	}

	@Override
	public boolean updateStudent(Student s) {

		int res = 0;

		String query = "update student set sname=?,location=?,branch=?,password=?,phone=? where sid=?";

		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, s.getSname());
			ps.setString(2, s.getLocation());
			ps.setString(3, s.getBranch());
			ps.setString(4, s.getPassword());
			ps.setLong(5, s.getPhone());
			ps.setInt(6, s.getSid());

			res = ps.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return res > 0;
	}

	@Override
	public boolean deleteStudent(Student s) {
		int res = 0;
		String Query = "delete from student where sid=?";

		try {
			PreparedStatement ps = con.prepareStatement(Query);
			ps.setLong(1, s.getSid());
			res = ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return res > 0;
	}

	@Override
	public Student getStudent(long phone, String password) {

		String Query = "select * from student where phone=? and password=?";

		try {
			PreparedStatement ps = con.prepareStatement(Query);

			ps.setLong(1, phone);
			ps.setString(2, password);

			ResultSet res = ps.executeQuery();

			if (res.next()) {
				Student s = new Student();
				s.setSid(res.getInt("sid"));
				s.setSname(res.getString("sname"));
				s.setEmail(res.getString("email"));
				s.setPhone(res.getLong("phone"));
				s.setBranch(res.getString("branch"));
				s.setLocation(res.getString("location"));
				s.setPassword(res.getString("password"));
				return s;
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public Student getStudent(String email, long phone) {

		String query = "select * from student where email=? and phone=?";

		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, email);
			ps.setLong(2, phone);

			ResultSet res = ps.executeQuery();
			if (res.next()) {
				Student s = new Student();
				s.setPassword(res.getString("password"));
				return s;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<Student> getStudent() {
		String query = "select * from student where sid!=1";
		ArrayList<Student> al = new ArrayList<Student>();
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ResultSet res = ps.executeQuery();

			while (res.next()) {
				Student s = new Student();
				s.setSid(res.getInt("sid"));
				s.setSname(res.getString("sname"));
				s.setEmail(res.getString("email"));
				s.setPhone(res.getLong("phone"));
				s.setBranch(res.getString("branch"));
				s.setLocation(res.getString("location"));
				s.setPassword(res.getString("password"));

				al.add(s);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return al;
	}
}
