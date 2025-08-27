<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Upload File</title>
</head>
<body>

	<form action="<%= application.getContextPath() %>/upload" method="post" enctype="multipart/form-data">
	
		<label> Upload File: </label>
		<input type="file"  name="file"/>
	
		<input type="submit" />
	
	</form>

</body>
</html>