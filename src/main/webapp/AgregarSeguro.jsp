<%@page import="entidades.TipoSeguros"%>
<%@page import="entidades.TipoSegurosDao"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<a href="Inicio.jsp">Inicio</a>
	<a href="${pageContext.request.contextPath}/servletsSeguros">Agregar Seguros</a>
	<a href="${pageContext.request.contextPath}/servletsSeguros">Listar Seguros</a>
	
	<%
    ArrayList<TipoSeguros> listaTipos = (ArrayList<TipoSeguros>) request.getAttribute("listaTipos");
	
	Integer proximoId = (Integer) request.getAttribute("proximoId");
    
    %>
	
	<form action="servletsSeguros" method="post">
	<h1>Agregar Seguro</h1>
		Id Seguro:
		<%=(proximoId != null) ? proximoId : "se asignará automáticamente"%>
		<br> Descripción: <input type="text" name="descripcion"> <br>
	     Tipo de Seguro: 
	    <select name="tipoSeguro">
        <% if (listaTipos != null) {
            for (TipoSeguros ts : listaTipos) { %>
                <option value="<%=ts.getIdTipo()%>"><%=ts.getDescirpcion()%></option>
        <% }} %>
    </select> <br>
	Costo contratación: <input type="text" name="contratacion"> <br>
	Costo Máximo Asegurado: <input type="text" name="costoMaximo"> <br>
	<input type="submit" name="btnAceptar" value="Aceptar"> <br>
	</form>
	
		<%
	int filas = 0;
	if(request.getAttribute("cantFilas")!=null){
		
		filas = Integer.parseInt(request.getAttribute("cantFilas").toString());
	}
	

	%>



	<%
	if (filas == 1) {
	%>
	
	Usuario agregado con exito
	<%
	}
	%>

</body>
</html>