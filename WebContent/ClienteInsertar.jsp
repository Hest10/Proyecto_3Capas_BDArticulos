
<%@ page contentType="text/html; charset=ISO-8859-1" %>
<html><body>
<h2>Insertar cliente</h2>
<form action="ServletClientes" method="post">
DNI: <input name="dni"><br>Nombre: <input name="nombre"><br>
Apellido: <input name="apellido"><br>Fecha nacimiento: <input name="fechaNacimiento" type="date"><br>
Direccion: <input name="direccion"><br>Nacionalidad: <input name="nacionalidad"><br>
Provincia: <input name="provincia"><br>Genero: <input name="genero"><br>
Email: <input name="email"><br>Telefono: <input name="telefono"><br>
<input type="submit" value="Guardar">
</form>
<a href="Principal.jsp">Volver</a>
</body></html>
