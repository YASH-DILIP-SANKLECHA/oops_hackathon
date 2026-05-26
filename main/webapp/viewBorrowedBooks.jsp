<%@ page import="java.sql.*" %>
<%@ page import="com.library.db.DBConnection" %>

<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="style.css">
<title>Borrowed Books</title>
</head>
<body>

<h2>Borrowed Books</h2>

<table border="1" cellpadding="5">

<tr>
<th>Book ID</th>
<th>USN</th>
<th>Borrow Date</th>
<th>Due Date</th>
</tr>

<%
try
{
    Connection con =
            DBConnection.getConnection("borrowreturndb");

    PreparedStatement cleanup =
            con.prepareStatement(
            "delete from borrowreturn where borrow_date is null or due_date is null");

    cleanup.executeUpdate();

    PreparedStatement ps =
            con.prepareStatement(
            "select * from borrowreturn order by due_date");

    ResultSet rs = ps.executeQuery();

    boolean found = false;

    while(rs.next())
    {
        found = true;
%>

<tr>
<td><%= rs.getInt("book_id") %></td>
<td><%= rs.getString("usn") %></td>
<td><%= rs.getDate("borrow_date") %></td>
<td><%= rs.getDate("due_date") %></td>
</tr>

<%
    }

    if(!found)
    {
%>

<tr>
<td colspan="4">
No Books Currently Borrowed
</td>
</tr>

<%
    }
}
catch(Exception e)
{
    out.println(e);
}
%>

</table>

<br><br>

<a href="librarianDashboard.jsp">
Back To Dashboard
</a>

</body>
</html>