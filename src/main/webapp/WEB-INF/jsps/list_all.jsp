<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>List All Employee Data</title>
</head>
<body>
<h2>List All Employee Data</h2>
<hr>
<table border="1">
<tr>
<th>First Name</th>
<th>Last Name</th>
<th>Email</th>
<th>Mobile</th>
<th>Delete</th>
<th>Update</th>
</tr>

<c:forEach var="alldata" items="${alldata}">
<tr>
<td>${alldata.fname}</td>
<td>${alldata.lname}</td>
<td>${alldata.email}</td>
<td>${alldata.mobile}</td>
<td><a href="delete?id=${alldata.id}">delete</a></td>
<td><a href="update?id=${alldata.id}">update</a></td>
</tr>
</c:forEach>


</table>
</body>
</html>