<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="style.css">
<title>Add Book</title>
</head>
<body>

<h2>Add Book</h2>

<form action="AddBookServlet" method="post">

Book Name :
<input type="text" name="bookname">
<br><br>

Book ID :
<input type="text" name="bookid">
<br><br>

Author Name :
<input type="text" name="authorname">
<br><br>

Copies Available :
<input type="text" name="copies">
<br><br>

Rack Number :
<input type="text" name="racknumber">
<br><br>

<input type="submit" value="Add Book">

</form>

<br><br>

<a href="librarianDashboard.jsp">Back</a>

</body>
</html>