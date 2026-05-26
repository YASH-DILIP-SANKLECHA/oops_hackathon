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

@WebServlet("/LibrarianLoginServlet")
public class LibrarianLoginServlet extends HttpServlet
{
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
                          throws ServletException, IOException
    {
        String id = req.getParameter("userid");
        String pass = req.getParameter("password");
        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();

        try
        {
            Connection con =
                    DBConnection.getConnection("librarianlogindb");

            PreparedStatement ps =
                    con.prepareStatement(
                    "select * from librarianlogin where id=? and password=?");

            ps.setString(1, id);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if(rs.next())
            {
                res.sendRedirect("librarianDashboard.jsp");
            }
            else
            {
                out.println("Invalid Librarian Login");
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}