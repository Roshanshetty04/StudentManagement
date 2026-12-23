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
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");

		String phno = req.getParameter("phno") == null ? "" : req.getParameter("phno").trim();
		String password = req.getParameter("password");

		if (!phno.matches("\\d{7,15}") || password == null || password.isEmpty()) {
			Json.send(resp, 400, Json.error("Enter your phone number and password."));
			return;
		}

		StudentDao dao = new StudentDaoImp();
		Student s = dao.getStudent(Long.parseLong(phno), password);

		if (s == null) {
			Json.send(resp, 401, Json.error("Invalid phone number or password."));
			return;
		}

		// start a fresh session for the logged-in student
		HttpSession old = req.getSession(false);
		if (old != null)
			old.invalidate();
		HttpSession session = req.getSession(true);
		session.setAttribute(Json.SESSION_KEY, s);

		// sid == 1 is the admin, same as Login.java
		Json.send(resp, 200, "{\"ok\":true,\"admin\":" + (s.getSid() == Json.ADMIN_SID) + "}");
	}
}
