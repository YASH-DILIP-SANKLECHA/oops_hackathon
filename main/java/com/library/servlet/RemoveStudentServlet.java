package com.library.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.library.db.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RemoveStudentServlet")
public class RemoveStudentServlet extends HttpServlet
{
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
                          throws ServletException, IOException
    {
        String usn = req.getParameter("usn");

        PrintWriter out = res.getWriter();

        try
        {
            Connection con1 =
                DBConnection.getConnection("studentdetailsdb");

            Connection con2 =
                DBConnection.getConnection("studentlogindb");

            PreparedStatement check =
                con1.prepareStatement(
                "select * from studentdetails where usn=?");

            check.setString(1, usn);

            ResultSet rs = check.executeQuery();

            if(rs.next())
            {
                if(rs.getInt("no_of_copies") > 0)
                {
                    out.println("RETURN ALL BOOKS FIRST");
                    return;
                }
            }

            PreparedStatement ps1 =
                con1.prepareStatement(
                "delete from studentdetails where usn=?");

            ps1.setString(1, usn);
            ps1.executeUpdate();

            PreparedStatement ps2 =
                con2.prepareStatement(
                "delete from studentlogin where id=?");

            ps2.setString(1, usn);
            ps2.executeUpdate();

            out.println("STUDENT REMOVED SUCCESSFULLY");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}