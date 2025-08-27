<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Img Success</title>
</head>
<body>

	<h1>Img Successfully uploaded</h1>
	
	<img src="<%= application.getContextPath() %>/resources/uploaded_img/${img}" height="200px" />

</body>
</html>