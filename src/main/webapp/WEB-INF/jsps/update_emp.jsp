<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Update Employee Details</title>
</head>

<body bgcolor="pink">

    <h2>Update Employee Details</h2>
    <hr color="Blue">
    
    <form name="empForm" action="updateemp" method="post">
    <pre>
    <input type="hidden" name="id" value="${empdata.id}"/>
      First Name:<input type="text" name="fname" value="${empdata.fname}"/>
      
      Last Name :<input type="text" name="lname" value="${empdata.lname}"/>
      
      Email     :<input type="text" name="email" value="${empdata.email}"/>
    
      Mobile    :<input type="text" name="mobile" value="${empdata.mobile}"/>
      
   
      <input type="submit" value="UpdateEmployeeData" />
      </pre>
    </form>

</body>
</html>

