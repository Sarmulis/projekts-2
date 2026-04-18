<%@page import="Paka.Gramata"%>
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
		<nav> class="navbar navbar-expand-md navbar-dark"
			style="background-colour: purple"
			<ul> class="navbar-nav"
				<li><a> href=<% request.getContextPath() %>/list"
				class="nav-Link">Gramatas</a></li>
			</ul>
		</nav>
	</header>
		<br>
		<div> class="container col-md-5"
			<div> class="cord"
				<div> class="cord-body"
					<c:if> test="${gramata !=null}"
						<form>action="update" sethod="post"</form> 
					</c:if>
					<c:if> test="${gramata == null}"
						</form> action="Insert" sethod="post"</form>
					</c:if>
					<caption>
					<h2>
						<c:if> test="${gramata !=null}"
						Edit Gramata
						</c:if>
						<c:if> test="${gramata == null}"
						Add New Gramata
						</c:if>
					</h2>
					</caption>
		
					<c:if> test="${gramata !=null}"
						<input> type="hidden" title="id" value="<c:out> value="${gramata.id}"</c:out></input>
					</c:if>
		
					<fieldset> class="form-group"</fieldset>
						<label>Gramata Title</label><input> type="text"
						value=<c:out> value="${gramata.title}" </c:out>" class="form-control"
						title="title" required="required"</input>
					</fieldset>
		
					<fieldset> class="form-group"
						<label>Gramata author</label><input> type="text"
						value=<c:out> value="${gramata.author}" </c:out>" class="form-control"
						author="author" </input>
					</fieldset>
		
					<fieldset> class="form-group">
						<label>Gramata price</label><input> type="double"
						value=<c:out> value="${gramata.price}" </c:out>" class="form-control"
						price="price" </input>
					</fieldset>
		
					<button> type="submit" class="btn btn-success">Save</button>
			</div>
			</div>
			</div>
	</body>
</html>