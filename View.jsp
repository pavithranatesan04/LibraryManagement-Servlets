<%@ page import="com.wipro.book.bean.BookBean" %>

<html>
<head>
<title>View Book</title>
</head>
<body>

<%
BookBean book =
(BookBean)request.getAttribute("bookBean");
%>

ISBN :
<%= book.getIsbn() %>
<br><br>

Book Name :
<%= book.getBookName() %>
<br><br>

Book Type :
<%= book.getBookType() %>
<br><br>

Cost :
<%= book.getCost() %>
<br><br>

Author Name :
<%= book.getAuthor().getAuthorName() %>
<br><br>

Contact No :
<%= book.getAuthor().getContactNo() %>

</body>
</html>