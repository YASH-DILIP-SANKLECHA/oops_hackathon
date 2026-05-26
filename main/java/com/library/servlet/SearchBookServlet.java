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

@WebServlet("/SearchBookServlet")
public class SearchBookServlet extends HttpServlet
{
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
                          throws ServletException, IOException
    {
        int bookid =
                Integer.parseInt(
                req.getParameter("bookid"));

        res.setContentType("text/html;charset=UTF-8");

        PrintWriter out = res.getWriter();

        try
        {
            Connection con =
                    DBConnection.getConnection(
                    "bookdetailsdb");

            PreparedStatement ps =
                    con.prepareStatement(
                    "select * from bookdetails where book_id=?");

            ps.setInt(1, bookid);

            ResultSet rs =
                    ps.executeQuery();

            out.println("<html>");
            out.println("<head>");
            out.println("<title>Search Result</title>");
            out.println("<link rel='stylesheet' href='style.css'>");
            out.println("</head>");
            out.println("<body>");

            out.println("<div class='header'>");
            out.println("<h1>SDMCET CENTRAL LIBRARY</h1>");
            out.println("<p>Library Management System</p>");
            out.println("</div>");

            if(rs.next())
            {
                out.println("<h2>Book Details</h2>");

                out.println("<table>");

                out.println("<tr>");
                out.println("<th>Field</th>");
                out.println("<th>Value</th>");
                out.println("</tr>");

                out.println("<tr>");
                out.println("<td>Book Name</td>");
                out.println("<td>"
                        + rs.getString("book_name")
                        + "</td>");
                out.println("</tr>");

                out.println("<tr>");
                out.println("<td>Book ID</td>");
                out.println("<td>"
                        + rs.getInt("book_id")
                        + "</td>");
                out.println("</tr>");

                out.println("<tr>");
                out.println("<td>Author Name</td>");
                out.println("<td>"
                        + rs.getString("author_name")
                        + "</td>");
                out.println("</tr>");

                out.println("<tr>");
                out.println("<td>Copies Available</td>");
                out.println("<td>"
                        + rs.getInt("copies_available")
                        + "</td>");
                out.println("</tr>");

                out.println("<tr>");
                out.println("<td>Rack Number</td>");
                out.println("<td>"
                        + rs.getString("rack_number")
                        + "</td>");
                out.println("</tr>");

                out.println("</table>");
            }
            else
            {
                out.println("<h2>BOOK NOT FOUND</h2>");
            }

            out.println("<br><br>");
            out.println("<a href='searchBook.jsp'>Search Again</a>");

            out.println("</body>");
            out.println("</html>");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}