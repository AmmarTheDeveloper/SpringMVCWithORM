<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Student Registration Form</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f2f2f2;
        display: flex;
        justify-content: center;
        align-items: center;
        min-height: 100vh;
        padding-block:50px; 
    }

    .form-container {
        background-color: #fff;
        padding: 30px;
        border-radius: 10px;
        box-shadow: 0px 4px 10px rgba(0,0,0,0.1);
        width: 400px;
    }

    h2 {
        text-align: center;
        margin-bottom: 20px;
        color: #333;
    }

    label {
        display: block;
        margin-bottom: 5px;
        font-weight: bold;
    }

    input[type="text"],
    input[type="date"],
    select {
        width: 100%;
        padding: 8px 10px;
        margin-bottom: 15px;
        border: 1px solid #ccc;
        border-radius: 5px;
    }

    select[multiple] {
        height: 100px;
    }

    .gender, .student-type {
        margin-bottom: 15px;
    }

    .gender input {
        margin-right: 5px;
    }

    .submit-btn {
        width: 100%;
        padding: 10px;
        background-color: #4CAF50;
        border: none;
        border-radius: 5px;
        color: white;
        font-size: 16px;
        cursor: pointer;
    }

    .submit-btn:hover {
        background-color: #45a049;
    }
</style>
</head>
<body>

<div class="form-container">
    <h2>Student Registration</h2>
    <form action="form" method="post">
    	
    	<p style="color:red">
    	
    		<form:errors path="student.*"/>
    	
    	</p>
    	
    
        <label for="name">Name:</label>
        <input type="text" id="name" name="name" placeholder="Enter your name" required>

        <label for="studentId">ID:</label>
        <input type="text" id="studentId" name="id" placeholder="Enter your ID" required>

        <label for="dob">Date of Birth:</label>
        <input type="date" id="dob" name="dob" required>

        <label for="courses">Courses:</label>
        <select id="courses" name="courses" multiple required>
            <option value="math">Mathematics</option>
            <option value="physics">Physics</option>
            <option value="chemistry">Chemistry</option>
            <option value="biology">Biology</option>
            <option value="cs">Computer Science</option>
        </select>

        <div class="gender">
            <label>Gender:</label>
            <input type="radio" id="male" name="gender" value="male" required>
            <label for="male" style="display:inline;">Male</label>
            <input type="radio" id="female" name="gender" value="female">
            <label for="female" style="display:inline;">Female</label>
            <input type="radio" id="other" name="gender" value="other">
            <label for="other" style="display:inline;">Other</label>
        </div>

        <div class="student-type">
            <label for="type">Student Type:</label>
            <select id="type" name="type" required>
                <option value="">Select type</option>
                <option value="old">Old Student</option>
                <option value="new">New Student</option>
            </select>
        </div>
        
        <h3>Address</h3>
	
	<div>
		
		<label for="street">Street:</label>
        <input type="text" id="street" name="address.street" required>
		
	</div>

		<div>
		
		<label for="pincode">Pincode:</label>
        <input type="text" id="pincode" name="address.pincode" required>
		
	</div>
	

        <button type="submit" class="submit-btn">Submit</button>
    </form>
</div>

</body>
</html>
