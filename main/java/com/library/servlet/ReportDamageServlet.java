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

@WebServlet("/ReportDamageServlet")
public class ReportDamageServlet extends HttpServlet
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

            Connection studentCon =
                    DBConnection.getConnection("studentdetailsdb");

            Connection transCon =
                    DBConnection.getConnection("transactiondetailsdb");

            PreparedStatement ps1 =
                    borrowCon.prepareStatement(
                    "select * from borrowreturn where book_id=? and usn=?");

            ps1.setInt(1, bookid);
            ps1.setString(2, usn);

            ResultSet rs1 = ps1.executeQuery();

            if(!rs1.next())
            {
                out.println("THIS STUDENT HAS NOT BORROWED THIS BOOK");
                return;
            }

            PreparedStatement ps2 =
                    studentCon.prepareStatement(
                    "select * from studentdetails where usn=?");

            ps2.setString(1, usn);

            ResultSet rs2 = ps2.executeQuery();

            int count = 0;

            if(rs2.next())
            {
                count =
                        rs2.getInt("no_of_copies");
            }

            PreparedStatement ps3 =
                    studentCon.prepareStatement(
                    "update studentdetails set no_of_copies=? where usn=?");

            ps3.setInt(1, count - 1);
            ps3.setString(2, usn);

            ps3.executeUpdate();

            PreparedStatement ps4 =
                    borrowCon.prepareStatement(
                    "delete from borrowreturn where book_id=? and usn=?");

            ps4.setInt(1, bookid);
            ps4.setString(2, usn);

            ps4.executeUpdate();

            PreparedStatement ps5 =
                    transCon.prepareStatement(
                    "insert into transactiondetails(credit_debit,cause,amount,trans_date,trans_time,usn) values(?,?,?,?,?,?)");

            ps5.setString(1, "CREDIT");

            ps5.setString(2,
                    "BOOK DAMAGE FINE");

            ps5.setInt(3, 1000);

            ps5.setDate(4,
                    Date.valueOf(LocalDate.now()));

            ps5.setTime(5,
                    new java.sql.Time(
                    System.currentTimeMillis()));

            ps5.setString(6, usn);

            ps5.executeUpdate();

            out.println("<h2>BOOK DAMAGE RECORDED</h2>");
            out.println("Book ID : " + bookid + "<br>");
            out.println("USN : " + usn + "<br>");
            out.println("Damage Fine : Rs.1000");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}