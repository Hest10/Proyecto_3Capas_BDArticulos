<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%@ page import="java.util.List,entidad.Cliente,java.net.URLEncoder" %>


<%!
    // Escapa texto para insertarlo como valor de un atributo o texto HTML.
    private String escapeHtml(Object valor) {
        if (valor == null) return "";
        String texto = String.valueOf(valor);
        return texto.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#x27;");
    }
%>

<!DOCTYPE html><html><head><meta charset="UTF-8"><title>Clientes</title></head>

<body>
	<h2>Clientes</h2>
	<% if ("true".equals(request.getParameter("eliminado"))) { %><p>Registro eliminado correctamente.</p>
	<% } else if ("false".equals(request.getParameter("eliminado"))) { %><p>No se pudo eliminar el registro. Verifique la conexión y la base de datos.</p><% } %>
	<% if ("true".equals(request.getParameter("modificado"))) { %><p>Cliente modificado correctamente.</p>
	<% } else if ("false".equals(request.getParameter("modificado"))) { %><p>No se pudo modificar el cliente.</p><% } %>
	
	
	<form action="${pageContext.request.contextPath}/ServletClientes" method="get">
	    <input type="hidden" name="Param" value="list">
	    <label for="busqueda">Buscar por ID, DNI, nombre, apellido o email:</label>
	    <input id="busqueda" type="text" name="busqueda" value="<%= escapeHtml(request.getAttribute("busqueda")) == null ? "" : ((String) request.getAttribute("busqueda")).replace("&", "&amp;").replace("\"", "&quot;").replace("<", "&lt;").replace(">", "&gt;") %>">
	    <button type="submit">Buscar</button>
	    <a href="${pageContext.request.contextPath}/ServletClientes?Param=list">Limpiar</a>
	</form>
		
	<p>Resultados: <%= request.getAttribute("totalRegistros") == null ? 0 : request.getAttribute("totalRegistros") %></p>
	
	
	
	<table border="1"><thead><tr><th>ID</th><th>DNI</th><th>Nombre</th><th>Apellido</th><th>Fecha nacimiento</th><th>Dirección</th><th>Nacionalidad</th><th>Provincia</th><th>Género</th><th>Email</th><th>Teléfono</th><th>Acciones</th></tr></thead>
	
	<tbody>
			<% List<Cliente> lista = (List<Cliente>) request.getAttribute("lista"); 
			if (lista != null && !lista.isEmpty()) 
				for (Cliente c : lista) { String formId = "formCliente" + c.getIdCliente(); %>
			
						<tr>
						<td><%= c.getIdCliente() %>
						<form id="<%= formId %>" action="${pageContext.request.contextPath}/ServletClientes" method="post">
						<input type="hidden" name="idCliente" value="<%= c.getIdCliente() %>">
						</form>
						</td>
						
						<td><input form="<%= formId %>" name="dni" type="number" value="<%= c.getDni() %>" required></td>
						<td>
						<input form="<%= formId %>" name="nombre" value="<%= escapeHtml(c.getNombre()) %>"required maxlength="45">
						</td>
						
						<td><input form="<%= formId %>" name="apellido" value="<%= escapeHtml(c.getApellido()) %>" maxlength="45"></td>
						<td><input form="<%= formId %>" name="fechaNacimiento" type="date" value="<%= c.getFechaNacimiento() == null ? "" : c.getFechaNacimiento().toString() %>"></td>
						<td><input form="<%= formId %>" name="direccion" value="<%= escapeHtml(c.getDireccion()) %>"  maxlength="45"></td>
						<td><input form="<%= formId %>" name="nacionalidad" value="<%= escapeHtml(c.getNacionalidad()) %>" maxlength="45"></td>
						<td><input form="<%= formId %>" name="provincia" value="<%= escapeHtml(c.getProvincia()) %>" maxlength="45"></td>
						<td><input form="<%= formId %>" name="genero" value="<%= escapeHtml(c.getGenero()) %>"  maxlength="45"></td>
						<td><input form="<%= formId %>" name="email" type="email" value="<%= escapeHtml(c.getEmail()) %>" maxlength="45"></td>
						<td><input form="<%= formId %>" name="telefono" type="number" value="<%= c.getTelefono() %>" required></td>
						<td><input form="<%= formId %>" type="submit" name="btnModificar" value="Modificar"><input form="<%= formId %>" type="submit" name="btnEliminar" value="Eliminar" onclick="return confirm('¿Desactivar este cliente?');"></td></tr>
						
					<% } else { %><tr><td colspan="12">No se encontraron clientes.</td></tr><% } %>
					
	</tbody>
	</table>
	
	
	<% int paginaActual = request.getAttribute("pagina") == null ? 1 : (Integer) request.getAttribute("pagina"); 
	int paginas = request.getAttribute("totalPaginas") == null ? 1 : (Integer) request.getAttribute("totalPaginas"); 
	String q = request.getAttribute("busqueda") == null ? "" : (String) request.getAttribute("busqueda"); 
			String qUrl = URLEncoder.encode(q, "UTF-8"); %>
	
	
	<p>Página <%= paginaActual %> de <%= paginas %></p>
	
	<% if (paginaActual > 1) { %>
	<a href="${pageContext.request.contextPath}/ServletClientes?Param=list&amp;busqueda=<%= qUrl %>&amp;pagina=<%= paginaActual - 1 %>">Anterior</a>
	<% } %>
	
		
		
	<% for (int p = 1; p <= paginas; p++) { 
			if (p == paginaActual) { %>
					 <strong><%= p %></strong> <% 
			} else { %> 
					<a href="${pageContext.request.contextPath}/ServletClientes?Param=list&amp;busqueda=<%= qUrl %>&amp;pagina=<%= p %>"><%= p %></a> 
	<% } } %>
	
	}
	
	<% if (paginaActual < paginas) { %>
			<a href="${pageContext.request.contextPath}/ServletClientes?Param=list&amp;busqueda=<%= qUrl %>&amp;pagina=<%= paginaActual + 1 %>">Siguiente</a>
	<% } %>
	
	
	<p><a href="${pageContext.request.contextPath}/Principal.jsp">Volver</a></p>
	</body></html>
