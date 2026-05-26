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

@WebServlet("/RemoveLibrarianServlet")
public class RemoveLibrarianServlet extends HttpServlet
{
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
                          throws ServletException, IOException
    {
        String id = req.getParameter("id");

        PrintWriter out = res.getWriter();

        try
        {
            Connection con =
                DBConnection.getConnection("librarianlogindb");

            PreparedStatement ps =
                con.prepareStatement(
                "delete from librarianlogin where id=?");

            ps.setString(1,id);

            ps.executeUpdate();

            out.println("LIBRARIAN REMOVED SUCCESSFULLY");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}