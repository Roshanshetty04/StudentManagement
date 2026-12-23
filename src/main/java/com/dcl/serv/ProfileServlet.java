package com.dcl.serv;

import java.io.IOException;

import com.dcl.dto.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Student s = Json.current(req);
		if (s == null) {
			Json.send(resp, 401, Json.error("Please log in."));
			return;
		}
		Json.send(resp, 200, "{\"ok\":true,\"student\":" + Json.student(s) + "}");
	}
}
