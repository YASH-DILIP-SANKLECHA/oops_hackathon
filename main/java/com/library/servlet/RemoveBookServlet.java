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

@WebServlet("/RemoveBookServlet")
public class RemoveBookServlet extends HttpServlet
{
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
                          throws ServletException, IOException
    {
        int bookid =
            Integer.parseInt(req.getParameter("bookid"));

        PrintWriter out = res.getWriter();

        try
        {
            Connection borrowCon =
                DBConnection.getConnection("borrowreturndb");

            Connection bookCon =
                DBConnection.getConnection("bookdetailsdb");

            PreparedStatement check =
                borrowCon.prepareStatement(
                "select * from borrowreturn where book_id=?");

            check.setInt(1,bookid);

            ResultSet rs = check.executeQuery();

            if(rs.next())
            {
                out.println("BOOK IS CURRENTLY ISSUED");
                return;
            }

            PreparedStatement ps =
                bookCon.prepareStatement(
                "delete from bookdetails where book_id=?");

            ps.setInt(1,bookid);

            ps.executeUpdate();

            out.println("BOOK REMOVED SUCCESSFULLY");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}