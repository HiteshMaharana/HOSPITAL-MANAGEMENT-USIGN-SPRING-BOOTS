<%@ page import="java.util.*,model.Book" %>

<html>
<head>
<title>Library Books</title>
</head>

<body>

<h2>Library Books</h2>

<table border="1">

<tr>
<th>ID</th>
<th>Title</th>
<th>Author</th>
<th>Issued To</th>
<th>Action</th>
</tr>

<%

List<Book> books = (List<Book>) request.getAttribute("books");

if(books != null){

for(Book b : books){

%>

<tr>

<td><%=b.getId()%></td>
<td><%=b.getTitle()%></td>
<td><%=b.getAuthor()%></td>
<td><%=b.getIssuedTo()%></td>

<td>

<form action="book" method="post">

<input type="hidden" name="action" value="delete">
<input type="hidden" name="id" value="<%=b.getId()%>">

<button type="submit">Delete</button>

</form>

</td>

</tr>

<%
}
}
%>

</table>

<br>

<h3>Add Book</h3>

<form action="book" method="post">

<input type="hidden" name="action" value="add">

Title:
<input type="text" name="title">

Author:
<input type="text" name="author">

<button type="submit">Add</button>

</form>

<br>

<a href="index.jsp">Back to Dashboard</a>

</body>
</html>