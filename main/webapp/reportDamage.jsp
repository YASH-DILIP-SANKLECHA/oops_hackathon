<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="style.css">
<title>Report Damaged Book</title>
</head>
<body>

<h2>Report Damaged Book</h2>

<form action="ReportDamageServlet" method="post">

Book ID :
<input type="text" name="bookid">
<br><br>

USN :
<input type="text" name="usn">
<br><br>

<input type="submit" value="Report Damage">

</form>

</body>
</html>