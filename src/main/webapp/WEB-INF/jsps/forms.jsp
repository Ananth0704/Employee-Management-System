<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>New Employee Details</title>
</head>

<body>

    <h2>New Employee Details</h2>
    <hr color="Blue">
    
    <form name="empForm" action="saveemp" method="post">
    <pre>
      First Name:<input type="text" name="fname" />
      
      Last Name :<input type="text" name="lname" />
      
      Email     :<input type="text" name="email" />
    
      Mobile    :<input type="text" name="mobile" />
      
   
      <input type="submit" value="SaveEmployeeData" />
      </pre>
    </form>

</body>
</html>

