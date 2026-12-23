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

@WebServlet("/update")
public class UpdateServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");

		Student s = Json.current(req);
		if (s == null) {
			Json.send(resp, 401, Json.error("Please log in."));
			return;
		}

		String sname = req.getParameter("sname") == null ? "" : req.getParameter("sname").trim();
		String branch = req.getParameter("branch") == null ? "" : req.getParameter("branch").trim();
		String location = req.getParameter("location") == null ? "" : req.getParameter("location").trim();

		if (sname.isEmpty() || branch.isEmpty() || location.isEmpty()) {
			Json.send(resp, 400, Json.error("Name, branch and location cannot be empty."));
			return;
		}
		if (sname.length() > 45 || branch.length() > 45 || location.length() > 45) {
			Json.send(resp, 400, Json.error("Each field can have at most 45 characters."));
			return;
		}

		// your updateStudent() also writes password and phone, so copy those from the session student
		Student updated = new Student();
		updated.setSid(s.getSid());
		updated.setPhone(s.getPhone());
		updated.setPassword(s.getPassword());
		updated.setSname(sname);
		updated.setBranch(branch);
		updated.setLocation(location);

		StudentDao dao = new StudentDaoImp();
		if (dao.updateStudent(updated)) {
			s.setSname(sname);
			s.setBranch(branch);
			s.setLocation(location);
			Json.send(resp, 200, "{\"ok\":true,\"student\":" + Json.student(s) + "}");
		} else {
			Json.send(resp, 500, Json.error("Unable to update."));
		}
	}
}
