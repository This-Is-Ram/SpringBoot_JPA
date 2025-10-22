<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Spring Boot JSP Example</title>
</head>
<body>

	<form action="add" method="post"}>
	    Enter Id: <input type="number" name="id"><br>
	    Enter Name: <input type="text" name="Name"><br>
		Enter tech: <input type="text" name="tech"><br>
	    <input type="submit" value="Add Alien">
	</form>

	<form action="get" method="get"}>
		    <input type="submit" value="Get Aliens">
	</form>
	
	<form action="getAlien" method="get"}>
		Enter Id: <input type="number" name="id"><br>
			    <input type="submit" value="Get Alien">
	</form>
	
	<form action="getByName" method="get"}>
			Enter Name: <input type="text" name="name"><br>
				    <input type="submit" value="Get By Name">
		</form>
	
	
</body>
</html>
