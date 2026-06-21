package com.registration;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter pw=resp.getWriter();
		
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		String mobile=req.getParameter("mobile");
		String gender=req.getParameter("gender");
		String course=req.getParameter("course");
		String address=req.getParameter("address");
		
		try(Connection con=DBConnection.getConnection();
		) {
			
			String sql="insert into registration values(reg_seq.NEXTVAL,?,?,?,?,?,?,?)";
			
			PreparedStatement ps=con.prepareStatement(sql);
			
			ps.setString(1,name);
			ps.setString(2,email);
			ps.setString(3,password);
			ps.setString(4,mobile);
			ps.setString(5,gender);
			ps.setString(6, course);
			ps.setString(7, address);
			
			int rows=ps.executeUpdate();
			
			if(rows>0) {
				pw.println("<h2>Registration Successfull</h2>");
				
			}else {
				pw.println("<h2>Registration Failed</h2>");
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
}
