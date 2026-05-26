<%@ page import="java.sql.*" %>
<%@ page import="com.library.db.DBConnection" %>

<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="style.css">
<title>Transaction Records</title>
</head>
<body>

<h2>Transaction Records</h2>

<table border="1" cellpadding="5">

<tr>
<th>SL No</th>
<th>Credit / Debit</th>
<th>Cause</th>
<th>Amount</th>
<th>Date</th>
<th>Time</th>
<th>USN</th>
</tr>

<%
int total = 0;

try
{
    Connection con =
            DBConnection.getConnection("transactiondetailsdb");

    PreparedStatement ps =
            con.prepareStatement(
            "select * from transactiondetails order by slno asc");

    ResultSet rs = ps.executeQuery();

    while(rs.next())
    {
        total += rs.getInt("amount");
%>

<tr>
<td><%= rs.getInt("slno") %></td>
<td><%= rs.getString("credit_debit") %></td>
<td><%= rs.getString("cause") %></td>
<td><%= rs.getInt("amount") %></td>
<td><%= rs.getDate("trans_date") %></td>
<td><%= rs.getTime("trans_time") %></td>
<td><%= rs.getString("usn") %></td>
</tr>

<%
    }
%>

<tr>
<td colspan="3">
<b>TOTAL COLLECTION</b>
</td>

<td>
<b><%= total %></b>
</td>

<td colspan="3">
&nbsp;
</td>
</tr>

<%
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