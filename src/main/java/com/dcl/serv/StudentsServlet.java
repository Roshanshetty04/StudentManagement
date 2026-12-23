package com.dcl.serv;

import java.io.IOException;
import java.util.List;

import com.dcl.dao.StudentDao;
import com.dcl.dao.StudentDaoImp;
import com.dcl.dto.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// Admin only (sid == 1): GET lists every student except the admin, POST deletes one student.
@WebServlet("/students")
public class StudentsServlet extends HttpServlet {

	private boolean checkAdmin(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		Student s = Json.current(req);
		if (s == null) {
			Json.send(resp, 401, Json.error("Please log in."));
			return false;
		}
		if (s.getSid() != Json.ADMIN_SID) {
			Json.send(resp, 403, Json.error("Admin access only."));
			return false;
		}
		return true;
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		if (!checkAdmin(req, resp))
			return;

		StudentDao dao = new StudentDaoImp();
		List<Student> list = dao.getStudent(); // select * from student where sid!=1

		StringBuilder sb = new StringBuilder("{\"ok\":true,\"students\":[");
		for (int i = 0; i < list.size(); i++) {
			if (i > 0)
				sb.append(",");
			sb.append(Json.student(list.get(i)));
		}
		sb.append("]}");
		Json.send(resp, 200, sb.toString());
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		if (!checkAdmin(req, resp))
			return;

		int sid;
		try {
			sid = Integer.parseInt(req.getParameter("sid"));
		} catch (NumberFormatException e) {
			Json.send(resp, 400, Json.error("Invalid student id."));
			return;
		}
		if (sid == Json.ADMIN_SID) {
			Json.send(resp, 400, Json.error("The admin account cannot be deleted here."));
			return;
		}

		Student target = new Student();
		target.setSid(sid);

		StudentDao dao = new StudentDaoImp();
		if (dao.deleteStudent(target)) {
			Json.send(resp, 200, "{\"ok\":true}");
		} else {
			Json.send(resp, 404, Json.error("Student not found."));
		}
	}
}
