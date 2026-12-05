
<%@ page contentType="text/html; charset=ISO-8859-1" %>
<html><body>
<h2>Insertar articulo</h2>

<form action="ServletArticulos" method="post">
Nombre: <input name="nombre"><br>
Precio: <input name="precio" type="number" step="0.01"><br>
Id Categoria: <input name="idCategoria" type="number"><br>

<input type="submit" value="Guardar">
</form>
<a href="Principal.jsp">Volver</a>
</body></html>
