package com.library.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;

import com.library.db.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/BorrowBookServlet")
public class BorrowBookServlet extends HttpServlet
{
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
                          throws ServletException, IOException
    {
        int bookid =
                Integer.parseInt(req.getParameter("bookid"));

        String usn =
                req.getParameter("usn");

        res.setContentType("text/html;charset=UTF-8");

        PrintWriter out = res.getWriter();

        try
        {
            Connection bookCon =
                    DBConnection.getConnection("bookdetailsdb");

            Connection studentCon =
                    DBConnection.getConnection("studentdetailsdb");

            Connection borrowCon =
                    DBConnection.getConnection("borrowreturndb");

            PreparedStatement ps1 =
                    studentCon.prepareStatement(
                    "select * from studentdetails where usn=?");

            ps1.setString(1, usn);

            ResultSet rs1 = ps1.executeQuery();

            out.println("<html>");
            out.println("<head>");
            out.println("<title>Borrow Book</title>");
            out.println("<link rel='stylesheet' href='style.css'>");
            out.println("</head>");
            out.println("<body>");

            out.println("<div class='header'>");
            out.println("<h1>SDMCET CENTRAL LIBRARY</h1>");
            out.println("<p>Library Management System</p>");
            out.println("</div>");

            if(!rs1.next())
            {
                out.println("<h2>INVALID STUDENT</h2>");
                out.println("<a href='borrowBook.jsp'>Back</a>");
                out.println("</body></html>");
                return;
            }

            int booksTaken =
                    rs1.getInt("no_of_copies");

            if(booksTaken >= 3)
            {
                out.println("<h2>BORROW LIMIT REACHED</h2>");
                out.println("<a href='borrowBook.jsp'>Back</a>");
                out.println("</body></html>");
                return;
            }

            PreparedStatement ps2 =
                    bookCon.prepareStatement(
                    "select * from bookdetails where book_id=?");

            ps2.setInt(1, bookid);

            ResultSet rs2 = ps2.executeQuery();

            if(!rs2.next())
            {
                out.println("<h2>BOOK ID DOES NOT EXIST</h2>");
                out.println("<a href='borrowBook.jsp'>Back</a>");
                out.println("</body></html>");
                return;
            }

            String bookName =
                    rs2.getString("book_name");

            int copies =
                    rs2.getInt("copies_available");

            if(copies <= 0)
            {
                out.println("<h2>BOOK OUT OF STOCK</h2>");
                out.println("<a href='borrowBook.jsp'>Back</a>");
                out.println("</body></html>");
                return;
            }

            PreparedStatement ps3 =
                    borrowCon.prepareStatement(
                    "select * from borrowreturn where book_id=? and usn=?");

            ps3.setInt(1, bookid);
            ps3.setString(2, usn);

            ResultSet rs3 = ps3.executeQuery();

            if(rs3.next())
            {
                out.println("<h2>BOOK ALREADY BORROWED</h2>");
                out.println("<a href='borrowBook.jsp'>Back</a>");
                out.println("</body></html>");
                return;
            }

            LocalDate borrowDate =
                    LocalDate.now();

            LocalDate dueDate =
                    borrowDate.plusDays(15);

            PreparedStatement ps4 =
                    borrowCon.prepareStatement(
                    "insert into borrowreturn(book_id,usn,borrow_date,return_date,due_date) values(?,?,?,?,?)");

            ps4.setInt(1, bookid);
            ps4.setString(2, usn);
            ps4.setDate(3, Date.valueOf(borrowDate));
            ps4.setNull(4, java.sql.Types.DATE);
            ps4.setDate(5, Date.valueOf(dueDate));

            ps4.executeUpdate();

            PreparedStatement ps5 =
                    bookCon.prepareStatement(
                    "update bookdetails set copies_available=? where book_id=?");

            ps5.setInt(1, copies - 1);
            ps5.setInt(2, bookid);

            ps5.executeUpdate();

            PreparedStatement ps6 =
                    studentCon.prepareStatement(
                    "update studentdetails set no_of_copies=? where usn=?");

            ps6.setInt(1, booksTaken + 1);
            ps6.setString(2, usn);

            ps6.executeUpdate();

            out.println("<h2>BOOK BORROWED SUCCESSFULLY</h2>");

            out.println("<table>");

            out.println("<tr><th>Field</th><th>Value</th></tr>");

            out.println("<tr><td>Book Name</td><td>"
                    + bookName + "</td></tr>");

            out.println("<tr><td>Student USN</td><td>"
                    + usn + "</td></tr>");

            out.println("<tr><td>Borrow Date</td><td>"
                    + borrowDate + "</td></tr>");

            out.println("<tr><td>Due Date</td><td>"
                    + dueDate + "</td></tr>");

            out.println("</table>");

            out.println("<br><br>");
            out.println("<a href='borrowBook.jsp'>Borrow Another Book</a>");

            out.println("</body>");
            out.println("</html>");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}