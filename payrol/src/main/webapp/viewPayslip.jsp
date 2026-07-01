<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<form action="MainServlet" method="post">
		<input type="hidden" name="operation" value="view">
		<table>
			<tr>
				<td>Employee Id</td>
				<td><input type="text" name="empid" /></td>
			</tr>
			<tr>
				<td>Month</td>
				<td><input type="text" name="month" /></td>
			</tr>
			<tr>
				<td>Year</td>
				<td><input type="text" name="year" /></td>
			</tr>
			<tr>
				<td><button type="submit">Submit</button></td>
			</tr>
		</table>
	</form>
</body>
</html>