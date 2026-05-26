<%@ page import="java.sql.*" %>
<%@ page import="com.library.db.DBConnection" %>

<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="style.css">
<title>Student Records</title>
</head>
<body>

<h2>Student Records</h2>

<table border="1" cellpadding="5">

<tr>
<th>Student Name</th>
<th>USN</th>
<th>Phone Number</th>
<th>Branch</th>
<th>Division</th>
<th>Books Borrowed</th>
</tr>

<%
try
{
    Connection con =
            DBConnection.getConnection("studentdetailsdb");

    PreparedStatement ps =
            con.prepareStatement(
            "select * from studentdetails");

    ResultSet rs = ps.executeQuery();

    while(rs.next())
    {
%>

<tr>
<td><%= rs.getString("student_name") %></td>
<td><%= rs.getString("usn") %></td>
<td><%= rs.getString("phone_number") %></td>
<td><%= rs.getString("branch") %></td>
<td><%= rs.getString("division") %></td>
<td><%= rs.getInt("no_of_copies") %></td>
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