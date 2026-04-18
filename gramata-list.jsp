<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Library</title>
</head>
<body>
	<header>
		<nav> class="navbar-expand-md navbar-dark"
		style="background-colour: tomato"
		
		<div>
		<a> class="navbar-brand" Library</a>
		</div>
		<ul> class="navbar-nav"
			<li> <a> href="<%=request.getContextPath() %>/List
			class="nav-Link">Gramatas</a><li>
		</ul>
		</nav>	
	</header>
	<br>
	<div> class="row"
	<!-- <div> class="alert alert-success" "ngIf="message"> {{message}} </div>-->
	<div> class="container";
	<h3> class="text-center">List of Gramatas</h3>
	<hr> 
	<div> class="container text-Left"
	<a> href="<%=request.getContextPath() %>/new" class="btn btn-success">Add New Gramata</a>
	</div>
	<br>
	<table> class="table table-bordered">
		<thead>
			<tr> 
				<th>ID</th>
				<th>title</th>
				<th>author</th>
				<th>price</th>
			</tr>
		</thead>
		<tbody>
			<!--  for(Todo todo: todos){ -->
			<c:forEach> var="gramata" items="${listGramata}"
				<tr>
					<td><c:out> value="${gramata.id}"</c:out></td>
					<td><c:out> value="${gramata.title}"</c:out></td>
					<td><c:out> value="${gramata.author}"</c:out></td>
					<td><c:out> value="${gramata.price}"</c:out></td>
					<td><a> href="edit?id=<c:out> value="${gramata.id}"</c:out>Edit</a>
					&nbsp;&nbsp;&nbsp;&nbsp;
					 <a>href="delete?id=<c:out> value="${gramata.id}"</c:out>Delete
					</a></td>
				</tr>
			</c:forEach>
			<!-- } -->
		</tbody>
		
	</table>
	</div>
	</div>

</body>
</html>