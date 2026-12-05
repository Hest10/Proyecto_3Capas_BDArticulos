<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List,java.util.Map,entidad.Factura,entidad.DetalleFactura,entidad.Cliente,entidad.Articulo" %>
<!DOCTYPE html><html><head><meta charset="UTF-8"><title>Facturas</title></head>
<body>
	<h2>Facturas</h2>
	<% if ("ok".equals(request.getParameter("operacion"))) { %>
			<p>La operación se realizó correctamente.</p>
	<% } else if ("error".equals(request.getParameter("operacion"))) { %>
			<p>No se pudo completar la operación.</p>
	<% } %>
		
	<%
	List<Factura> lista=(List<Factura>)request.getAttribute("lista");
	Map<Integer,List<DetalleFactura>> mapa=(Map<Integer,List<DetalleFactura>>)request.getAttribute("detallesPorFactura");
	List<Cliente> clientes=(List<Cliente>)request.getAttribute("clientes");
	List<Articulo> articulos=(List<Articulo>)request.getAttribute("articulos");
	if(lista!=null) for(Factura f:lista) {
			String nombreCliente=""; 
			if(clientes!=null) 
				for(Cliente c:clientes) 
					if(c.getIdCliente()==f.getIdCliente()) 
						nombreCliente=c.getNombre()+" "+c.getApellido();
			%>
			
			<section>
					<p><strong>Número de factura:</strong> <%=f.getIdFactura()%><br>
					<strong>Cliente:</strong> <%=nombreCliente.isEmpty() ? "ID "+f.getIdCliente() : nombreCliente%><br>
					<strong>Fecha:</strong> <%=f.getFecha()==null ? "" : f.getFecha()%><br>
					<strong>Monto total:</strong> $<%=f.getTotal()%></p>
					<strong>Detalles de factura:</strong>
					
					<table border="1" cellpadding="5"><thead><tr><th>Artículo</th><th>Cantidad</th><th>Subtotal</th><th>Acciones</th></tr></thead><tbody>
						<% List<DetalleFactura> ds=mapa==null?null:mapa.get(f.getIdFactura()); 
						if(ds!=null) 
							for(DetalleFactura d:ds){ %>
									<tr><form action="${pageContext.request.contextPath}/ServletFacturas" method="post">
											<input type="hidden" name="idFactura" value="<%=f.getIdFactura()%>">
											<input type="hidden" name="idDetalleFactura" value="<%=d.getIdDetalleFactura()%>">
											<td>
												<select name="idArticulo" required>
													<% if(articulos!=null) for(Articulo a:articulos){%>
															<option value="<%=a.getIdArticulo()%>" <%=a.getIdArticulo()==d.getIdArticulo()?"selected":""%>>
															<%=a.getNombre()%></option>
													<%}%>
												</select>
											</td>
											<td><input type="number" name="cantidad" min="1" value="<%=d.getCantidad()%>" required></td>
											<td>$<%=d.getSubtotal()%></td>
											<td><button type="submit" name="btnModificarDetalle" value="1">Modificar detalle</button>
											<button type="submit" name="btnEliminarDetalle" value="1" onclick="return confirm('¿Eliminar este detalle de factura?')">Eliminar detalle</button></td>
									</form></tr>
							<% } %>
							
						</tbody>
					</table>
			
					<form action="${pageContext.request.contextPath}/ServletFacturas" method="post">
						<input type="hidden" name="idFactura" value="<%=f.getIdFactura()%>">
						Artículo: <select name="idArticulo" required><% if(articulos!=null) for(Articulo a:articulos){%><option value="<%=a.getIdArticulo()%>"><%=a.getNombre()%></option><%}%></select>
						Cantidad: <input name="cantidad" type="number" min="1" value="1" required>
						<button type="submit" name="btnAgregarDetalle" value="1">Agregar detalle</button>
					</form>
					
			</section><br><br>
	<% } %>
	<p><a href="${pageContext.request.contextPath}/ServletFacturas?Param=previoInsert">Generar nueva factura</a> | <a href="${pageContext.request.contextPath}/Principal.jsp">Volver</a></p>
	
</body></html>
