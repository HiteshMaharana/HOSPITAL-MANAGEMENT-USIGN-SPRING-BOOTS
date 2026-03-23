<%

String role=(String)session.getAttribute("role");

%>

<h2>Dashboard</h2>

<% if(role.equals("superadmin")){ %>

<h3>Super Admin</h3>
<a href="addBook.jsp">Add Book</a>

<% } else if(role.equals("admin")){ %>

<h3>Admin</h3>
<a href="addBook.jsp">Add Book</a>

<% } else { %>

<h3>User</h3>

<form action="book" method="post">

<input type="hidden" name="action" value="issue">

<input type="submit" value="Issue Book">

</form>

<% } %>