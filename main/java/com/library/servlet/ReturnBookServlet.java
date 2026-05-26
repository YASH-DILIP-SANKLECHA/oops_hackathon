package com.library.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import com.library.db.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ReturnBookServlet")
public class ReturnBookServlet extends HttpServlet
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
            Connection borrowCon =
                    DBConnection.getConnection("borrowreturndb");

            Connection bookCon =
                    DBConnection.getConnection("bookdetailsdb");

            Connection studentCon =
                    DBConnection.getConnection("studentdetailsdb");

            Connection transCon =
                    DBConnection.getConnection("transactiondetailsdb");

            out.println("<html>");
            out.println("<head>");
            out.println("<title>Return Book</title>");
            out.println("<link rel='stylesheet' href='style.css'>");
            out.println("</head>");
            out.println("<body>");

            out.println("<div class='header'>");
            out.println("<h1>SDMCET CENTRAL LIBRARY</h1>");
            out.println("<p>Library Management System</p>");
            out.println("</div>");

            PreparedStatement ps1 =
                    borrowCon.prepareStatement(
                    "select * from borrowreturn where book_id=? and usn=?");

            ps1.setInt(1, bookid);
            ps1.setString(2, usn);

            ResultSet rs1 = ps1.executeQuery();

            if(!rs1.next())
            {
                out.println("<h2>THIS STUDENT HAS NOT BORROWED THIS BOOK</h2>");
                out.println("<a href='returnBook.jsp'>Back</a>");
                out.println("</body></html>");
                return;
            }

            LocalDate dueDate =
                    rs1.getDate("due_date").toLocalDate();

            LocalDate today =
                    LocalDate.now();

            long lateDays = 0;
            int fine = 0;

            if(today.isAfter(dueDate))
            {
                lateDays =
                        ChronoUnit.DAYS.between(dueDate, today);

                fine = (int)lateDays;
            }

            PreparedStatement ps2 =
                    bookCon.prepareStatement(
                    "select * from bookdetails where book_id=?");

            ps2.setInt(1, bookid);

            ResultSet rs2 = ps2.executeQuery();

            int copies = 0;
            String bookName = "";

            if(rs2.next())
            {
                copies =
                        rs2.getInt("copies_available");

                bookName =
                        rs2.getString("book_name");
            }

            PreparedStatement ps3 =
                    bookCon.prepareStatement(
                    "update bookdetails set copies_available=? where book_id=?");

            ps3.setInt(1, copies + 1);
            ps3.setInt(2, bookid);

            ps3.executeUpdate();

            PreparedStatement ps4 =
                    studentCon.prepareStatement(
                    "select * from studentdetails where usn=?");

            ps4.setString(1, usn);

            ResultSet rs4 = ps4.executeQuery();

            int count = 0;

            if(rs4.next())
            {
                count =
                        rs4.getInt("no_of_copies");
            }

            PreparedStatement ps5 =
                    studentCon.prepareStatement(
                    "update studentdetails set no_of_copies=? where usn=?");

            ps5.setInt(1, count - 1);
            ps5.setString(2, usn);

            ps5.executeUpdate();

            PreparedStatement ps6 =
                    borrowCon.prepareStatement(
                    "delete from borrowreturn where book_id=? and usn=?");

            ps6.setInt(1, bookid);
            ps6.setString(2, usn);

            ps6.executeUpdate();

            if(fine > 0)
            {
                PreparedStatement ps7 =
                        transCon.prepareStatement(
                        "insert into transactiondetails(credit_debit,cause,amount,trans_date,trans_time,usn) values(?,?,?,?,?,?)");

                ps7.setString(1, "CREDIT");
                ps7.setString(2, "LATE RETURN FINE");
                ps7.setInt(3, fine);

                ps7.setDate(4,
                        Date.valueOf(LocalDate.now()));

                ps7.setTime(5,
                        new java.sql.Time(
                        System.currentTimeMillis()));

                ps7.setString(6, usn);

                ps7.executeUpdate();
            }

            out.println("<h2>BOOK RETURNED SUCCESSFULLY</h2>");

            out.println("<table>");

            out.println("<tr><th>Field</th><th>Value</th></tr>");

            out.println("<tr><td>Book Name</td><td>"
                    + bookName + "</td></tr>");

            out.println("<tr><td>Student USN</td><td>"
                    + usn + "</td></tr>");

            out.println("<tr><td>Return Date</td><td>"
                    + today + "</td></tr>");

            out.println("<tr><td>Late Days</td><td>"
                    + lateDays + "</td></tr>");

            out.println("<tr><td>Fine</td><td>Rs. "
                    + fine + "</td></tr>");

            out.println("</table>");

            out.println("<br><br>");
            out.println("<a href='returnBook.jsp'>Return Another Book</a>");

            out.println("</body>");
            out.println("</html>");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}