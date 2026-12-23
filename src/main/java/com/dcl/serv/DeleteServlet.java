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

@WebServlet("/delete")
public class DeleteServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Student s = Json.current(req);
		if (s == null) {
			Json.send(resp, 401, Json.error("Please log in."));
			return;
		}

		StudentDao dao = new StudentDaoImp();
		if (dao.deleteStudent(s)) {
			req.getSession().invalidate();
			Json.send(resp, 200, "{\"ok\":true}");
		} else {
			Json.send(resp, 500, Json.error("Unable to delete."));
		}
	}
}
