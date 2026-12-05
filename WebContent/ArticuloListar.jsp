
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!--  indica que la página genera contenido HTML codificado en UTF-8. Esto permite representar correctamente 
caracteres como ñ, tildes y otros caracteres especiales. -->
<%@ page import="java.util.List,entidad.Articulo" %>
<!-- Importa la clase java.util.List: que permite trabajar con una lista de artículos. y entidad.Articulo para utilizar esa clase-->

<!DOCTYPE html>
<html>
	<head>
		
		<meta charset="UTF-8">
		<title>Artículos</title>
	</head>
	
	
	<body>
		<h2>Artículos</h2>
			<% if ("true".equals(request.getParameter("eliminado"))) { %>
				<p>Registro eliminado correctamente.</p>
			<% } 
			else if ("false".equals(request.getParameter("eliminado"))) { %>
				<p>No se pudo eliminar el registro. Verifique la conexión y la base de datos.</p>
			<% } %>
			
			
			<% if ("true".equals(request.getParameter("modificado"))) { %>
			<p>Artículo modificado correctamente.</p>
			<% } else if ("false".equals(request.getParameter("modificado"))) { %>
			<p>No se pudo modificar el artículo.</p><% } %>
			

			<table border="1">
			
				<thead>
				
					<tr><th>ID</th><th>Nombre</th><th>Precio</th><th>Categoría</th><th>Acciones</th></tr>
				</thead>
				
				<tbody>
				
					<% List<Articulo> lista = (List<Articulo>) request.getAttribute("lista"); 
					if (lista != null) for (Articulo a : lista) { 
						String formId = "formArticulo" + a.getIdArticulo(); %>
						
						<tr>
						<td><%= a.getIdArticulo() %> 
							<form id="<%= formId %>" action="${pageContext.request.contextPath}/ServletArticulos" method="post">
								<input type="hidden" name="idArticulo" value="<%= a.getIdArticulo() %>">
							</form>
						</td>
						
						 
						<td><input form="<%= formId %>" name="nombre" value="<%= a.getNombre() == null ? "" : a.getNombre() %>" required maxlength="45"></td>
						
						<td><input form="<%= formId %>" name="precio" type="number" step="0.01" min="0" value="<%= a.getPrecio() %>" required></td>
						
						<td><input form="<%= formId %>" name="idCategoria" type="number" min="1" value="<%= a.getIdCategoria() %>" required></td>
						<td><input form="<%= formId %>" type="submit" name="btnModificar" value="Modificar"><input form="<%= formId %>" type="submit" name="btnEliminar" value="Eliminar" onclick="return confirm('¿Desactivar este artículo?');"></td></tr>
						
					<% } %></tbody></table>

<p><a href="${pageContext.request.contextPath}/Principal.jsp">Volver</a></p></body></html>

