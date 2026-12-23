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

@WebServlet("/forgot")
public class ForgotServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");

		String email = req.getParameter("email") == null ? "" : req.getParameter("email").trim();
		String phno = req.getParameter("phno") == null ? "" : req.getParameter("phno").trim();

		if (email.isEmpty() || !phno.matches("\\d{7,15}")) {
			Json.send(resp, 400, Json.error("Enter your email and phone number."));
			return;
		}

		StudentDao dao = new StudentDaoImp();
		// uses getStudent(String email, long phone) from your DAO
		Student s = dao.getStudent(email, Long.parseLong(phno));

		if (s == null) {
			Json.send(resp, 404, Json.error("No account matches that email and phone numbers."));
		} else {
			Json.send(resp, 200, "{\"ok\":true,\"password\":" + Json.q(s.getPassword()) + "}");
		}
	}
}
