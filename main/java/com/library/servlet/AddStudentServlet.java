package com.library.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.library.db.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AddStudentServlet")
public class AddStudentServlet extends HttpServlet
{
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
                          throws ServletException, IOException
    {
        res.setContentType("text/html;charset=UTF-8");

        String name = req.getParameter("studentname");
        String usn = req.getParameter("usn");
        String phone = req.getParameter("phone");
        String branch = req.getParameter("branch");
        String division = req.getParameter("division");
        String password = req.getParameter("password");

        PrintWriter out = res.getWriter();

        try
        {
            Connection con1 =
                DBConnection.getConnection("studentdetailsdb");

            Connection con2 =
                DBConnection.getConnection("studentlogindb");

            PreparedStatement ps1 =
                con1.prepareStatement(
                "insert into studentdetails(student_name,usn,phone_number,branch,division,no_of_copies) values(?,?,?,?,?,0)");

            ps1.setString(1,name);
            ps1.setString(2,usn);
            ps1.setString(3,phone);
            ps1.setString(4,branch);
            ps1.setString(5,division);

            ps1.executeUpdate();

            PreparedStatement ps2 =
                con2.prepareStatement(
                "insert into studentlogin(id,password) values(?,?)");

            ps2.setString(1,usn);
            ps2.setString(2,password);

            ps2.executeUpdate();

            out.println("STUDENT ADDED SUCCESSFULLY");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}