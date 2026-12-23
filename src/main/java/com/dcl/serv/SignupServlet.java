package com.dcl.serv;

import java.io.IOException;

import com.dcl.dao.StudentDao;
import com.dcl.dao.StudentDaoImp;
import com.dcl.dto.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");

		String sname = trim(req.getParameter("sname"));
		String phno = trim(req.getParameter("phno"));
		String email = trim(req.getParameter("email"));
		String branch = trim(req.getParameter("branch"));
		String location = trim(req.getParameter("location"));
		String password = req.getParameter("password");
		String confirm = req.getParameter("confirm");

		if (sname.isEmpty() || phno.isEmpty() || email.isEmpty() || branch.isEmpty() || location.isEmpty()
				|| password == null || password.isEmpty()) {
			Json.send(resp, 400, Json.error("Fill in every field."));
			return;
		}
		if (!phno.matches("\\d{7,15}")) {
			Json.send(resp, 400, Json.error("Phone number must contain digits only (7 to 15)."));
			return;
		}
		// same check as SignUp.java: password and confirm password must match
		if (!password.equals(confirm)) {
			Json.send(resp, 400, Json.error("Passwords do not match."));
			return;
		}
		// schema columns are VARCHAR(45)
		if (sname.length() > 45 || email.length() > 45 || branch.length() > 45 || location.length() > 45
				|| password.length() > 45) {
			Json.send(resp, 400, Json.error("Each field can have at most 45 characters."));
			return;
		}

		Student s = new Student();
		s.setSname(sname);
		s.setPhone(Long.parseLong(phno));
		s.setEmail(email);
		s.setBranch(branch);
		s.setLocation(location);
		s.setPassword(password);

		StudentDao dao = new StudentDaoImp();
		if (dao.insertStudent(s)) {
			Json.send(resp, 200, "{\"ok\":true}");
		} else {
			Json.send(resp, 409, Json.error("Signup unsuccessful. This phone number or email is already registered."));
		}
	}

	private static String trim(String v) {
		return v == null ? "" : v.trim();
	}
}
