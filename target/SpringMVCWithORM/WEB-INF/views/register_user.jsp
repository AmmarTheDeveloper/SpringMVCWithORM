<html>
<head>
	<title>Add User</title>
	<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-LN+7fdVzj6u52u30Kp6M/trliBMCMKTyK833zpbD+pXdCLuTusPj697FH4R/5mcr" crossorigin="anonymous">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js" integrity="sha384-ndDqU0Gzau9qJ1lfW4pNLlhNTkCfHzAVBReH9diLvGRem5+R9g2FzA8ZGN954O5Q" crossorigin="anonymous"></script>
</head>
<body>


	<form class="mx-auto my-3" style="max-width: 550px;" action="user" method="post">

		<h1 class="my-3">Add User</h1>

		<div class="mb-3">
			<label for="name" class="form-label">Enter name</label> <input
				type="text" class="form-control" id="name" name="name"
				aria-describedby="emailHelp">
		</div>
		<div class="mb-3">
			<label for="age" class="form-label">Enter age</label> <input
				type="number" class="form-control" id="age" name="age"
				aria-describedby="emailHelp">
		</div>

		<button type="submit" class="btn btn-primary">Submit</button>
	</form>

</body>
</html>
