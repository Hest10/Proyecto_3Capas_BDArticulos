<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<h2>Formulario principal</h2> <br/><br/>
<a href="${pageContext.request.contextPath}/Principal.jsp">Inicio</a> <br/>
<a href="${pageContext.request.contextPath}/ServletArticulos?Param=previoInsert" >Insertar articulos</a> <br/>

<a href="${pageContext.request.contextPath}/ServletArticulos"  class="btn btn-primary w-100 my-2">Listar articulos</a> <br/><br/>

<a href="${pageContext.request.contextPath}/ServletClientes?Param=previoInsert">Insertar clientes</a> <br/>
<a href="${pageContext.request.contextPath}/ServletClientes?Param=list">Listar clientes</a> <br/>
<a href="${pageContext.request.contextPath}/ServletClientes?Param=editar">Modificar clientes</a> <br/><br/>

<a href="${pageContext.request.contextPath}/ServletFacturas?Param=previoInsert">Insertar facturas</a> <br/>
<a href="${pageContext.request.contextPath}/ServletFacturas?Param=list">Listar facturas</a> <br/>

<br/><br/>


</body>
</html>
