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

@WebServlet("/AddBookServlet")
public class AddBookServlet extends HttpServlet
{
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
                          throws ServletException, IOException
    {
        res.setContentType("text/html;charset=UTF-8");

        String bookName = req.getParameter("bookname");
        int bookId = Integer.parseInt(req.getParameter("bookid"));
        String authorName = req.getParameter("authorname");
        int copies = Integer.parseInt(req.getParameter("copies"));
        String rackNumber = req.getParameter("racknumber");

        PrintWriter out = res.getWriter();

        try
        {
            Connection con =
                    DBConnection.getConnection("bookdetailsdb");

            PreparedStatement check =
                    con.prepareStatement(
                    "select * from bookdetails where book_id=?");

            check.setInt(1, bookId);

            if(check.executeQuery().next())
            {
                out.println("BOOK ID ALREADY EXISTS");
                return;
            }

            PreparedStatement ps =
                    con.prepareStatement(
                    "insert into bookdetails(book_name,book_id,author_name,copies_available,rack_number) values(?,?,?,?,?)");

            ps.setString(1, bookName);
            ps.setInt(2, bookId);
            ps.setString(3, authorName);
            ps.setInt(4, copies);
            ps.setString(5, rackNumber);

            ps.executeUpdate();

            out.println("<h2>BOOK ADDED SUCCESSFULLY</h2>");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}