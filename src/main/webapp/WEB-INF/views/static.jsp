<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Static</title>

<link href="<c:url value="/resources/css/style.css" />" rel="stylesheet"/>
</head>
<body>

	<h1>welcome to static</h1>
	
	<img src="<c:url value="/resources/img/img.jfif" />" />
	
	<script src="<%= application.getContextPath() %>/resources/js/script.js"></script>

</body>
</html>