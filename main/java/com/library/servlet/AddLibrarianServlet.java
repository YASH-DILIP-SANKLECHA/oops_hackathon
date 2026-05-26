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

@WebServlet("/AddLibrarianServlet")
public class AddLibrarianServlet extends HttpServlet
{
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
                          throws ServletException, IOException
    {
        String id = req.getParameter("id");
        String password = req.getParameter("password");

        PrintWriter out = res.getWriter();

        try
        {
            Connection con =
                DBConnection.getConnection("librarianlogindb");

            PreparedStatement ps =
                con.prepareStatement(
                "insert into librarianlogin(id,password) values(?,?)");

            ps.setString(1,id);
            ps.setString(2,password);

            ps.executeUpdate();

            out.println("LIBRARIAN ADDED SUCCESSFULLY");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}