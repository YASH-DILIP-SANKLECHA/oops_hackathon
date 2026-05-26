<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="style.css">
<title>Library Management System</title>
</head>
<body>

<h2>Library Login</h2>

<form action="StudentLoginServlet" method="post">
User ID :
<input type="text" name="userid">
<br><br>

Password :
<input type="password" name="password">
<br><br>

<input type="submit" value="Student">
</form>

<br>

<form action="LibrarianLoginServlet" method="post">
User ID :
<input type="text" name="userid">
<br><br>

Password :
<input type="password" name="password">
<br><br>

<input type="submit" value="Librarian">
</form>

</body>
</html>