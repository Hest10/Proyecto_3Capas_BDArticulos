<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List,entidad.Cliente,entidad.Articulo" %>
<!DOCTYPE html>
<html>
<head>
		<meta charset="UTF-8"><title>Insertar factura</title>
				<script>
				
				function recalcular(){
					 var filas=document.querySelectorAll(".detalle"); 
					 
					 var total=0;
					
					 filas.forEach(function(f){
					
						 var s=f.querySelector(".subtotal"); 
						
						 var c=parseInt(f.querySelector("[name=cantidad]").value)||0; 
						
						 var p=parseFloat(f.querySelector("select").selectedOptions[0].getAttribute("data-precio"))||0; 
						
						var sub=c*p; 
						
						s.value=sub.toFixed(2); 
						
						total+=sub;
						
					});
					 document.getElementById("total").value=total.toFixed(2);
					 
				}
				
				function agregarDetalle(){
					
						var plantilla=document.getElementById("plantilla").innerHTML;
						
						 var cont=document.getElementById("detalles"); 
						
						 var div=document.createElement("div"); div.className="detalle"; 
						
						 div.innerHTML=plantilla; 
						 
						 cont.appendChild(div);
						
						Esta es la operación que hace que el nuevo detalle aparezca en la pantalla.*/
						 div.querySelector("select").addEventListener("change",recalcular); 
						
						 div.querySelector("[name=cantidad]").addEventListener("input",recalcular); 
						
						 recalcular();
						 
				}
				window.addEventListener("load",function(){agregarDetalle();});
				
				</script>
</head>

<body>
		<h2>Insertar factura</h2>
		<form action="${pageContext.request.contextPath}/ServletFacturas" method="post" onsubmit="return document.querySelectorAll('#detalles .detalle').length>0;">
				
				Número de factura: <strong><%= request.getAttribute("siguienteId") %> (siguiente ID autoincrementable)</strong><br><br>
				
				Cliente: <select name="idCliente" required>
						<option value="">Seleccione un cliente</option>
								<% List<Cliente> clientes=(List<Cliente>)request.getAttribute("clientes"); 
								if(clientes!=null) 
									for(Cliente c:clientes){ %>
										<option value="<%=c.getIdCliente()%>"><%=c.getNombre()%> <%=c.getApellido()%></option>
									<% } %>
				</select><br><br>
				
				Fecha: <input name="fecha" type="date" required><br><br>
				
				Monto total: <input id="total" type="text" value="0.00" readonly><br><br>
				
				<h3>Detalles de factura</h3>
				<div id="detalles"></div>
				
				<button type="button" onclick="agregarDetalle()">Agregar detalle</button><br><br>
				

				<input type="submit" value="Generar factura">
				
		</form>
						<div id="plantilla" style="display:none">
						<select name="idArticulo" required>
								
								<option value="">Seleccione artículo</option>
								
								<% List<Articulo> articulos=(List<Articulo>)request.getAttribute("articulos"); 
										if(articulos!=null) 
											for(Articulo a:articulos){ %>
												<option value="<%=a.getIdArticulo()%>" data-precio="<%=a.getPrecio()%>"><%=a.getNombre()%></option>
											<% } %>
								
						</select> 
						Cantidad: <input name="cantidad" type="number" min="1" value="1" required>
						Subtotal: <input class="subtotal" type="text" readonly>
						
						<button type="button" onclick="this.parentNode.remove();recalcular()">Quitar</button><br><br>
						
				</div>
		<p><a href="${pageContext.request.contextPath}/ServletFacturas?Param=list">Volver</a></p>
		
</body></html>
