package com.dcl.serv;

import java.io.IOException;

import com.dcl.dto.Student;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

// Small helper: builds JSON by hand (no extra library needed) and reads the logged-in student.
public class Json {

	public static final String SESSION_KEY = "student";
	public static final int ADMIN_SID = 1; // same rule as your console app

	public static String esc(String s) {
		if (s == null)
			return "";
		StringBuilder sb = new StringBuilder();
		for (char c : s.toCharArray()) {
			switch (c) {
			case '"':
				sb.append("\\\"");
				break;
			case '\\':
				sb.append("\\\\");
				break;
			case '\n':
				sb.append("\\n");
				break;
			case '\r':
				sb.append("\\r");
				break;
			case '\t':
				sb.append("\\t");
				break;
			default:
				if (c < 0x20) {
					sb.append(String.format("\\u%04x", (int) c));
				} else {
					sb.append(c);
				}
			}
		}
		return sb.toString();
	}

	public static String q(String s) {
		return "\"" + esc(s) + "\"";
	}

	// password is NOT included on purpose
	public static String student(Student s) {
		return "{\"sid\":" + s.getSid() + ",\"sname\":" + q(s.getSname()) + ",\"phone\":"
				+ q(String.valueOf(s.getPhone())) + ",\"email\":" + q(s.getEmail()) + ",\"branch\":" + q(s.getBranch())
				+ ",\"location\":" + q(s.getLocation()) + "}";
	}

	public static String error(String message) {
		return "{\"ok\":false,\"message\":" + q(message) + "}";
	}

	public static void send(HttpServletResponse resp, int status, String body) throws IOException {
		resp.setStatus(status);
		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");
		resp.getWriter().write(body);
	}

	// returns the logged-in student, or null if nobody is logged in
	public static Student current(HttpServletRequest req) {
		HttpSession session = req.getSession(false);
		if (session == null)
			return null;
		return (Student) session.getAttribute(SESSION_KEY);
	}
}
