<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="entidades.TipoSeguros"%>
<%@page import="entidades.TipoSegurosDao"%>
<%@page import="java.util.ArrayList"%>
<%@page import="entidades.Seguros"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
    <a href="Inicio.jsp">Inicio</a>
	<a href="${pageContext.request.contextPath}/servletsSeguros">Agregar Seguros</a>
	<a href="${pageContext.request.contextPath}/servletsSeguros?Param=1">Listar Seguros</a>
	
		<%
    ArrayList<TipoSeguros> listaTipos = (ArrayList<TipoSeguros>) request.getAttribute("listaTipos");
	
	Integer proximoId = (Integer) request.getAttribute("proximoId");
    
    %>
	
	
	<form action="servletsSeguros?Param=1" method="get">
	<h1>Tipo de seguro en la base de datos</h1>
	
	Busqueda por tipo de seguros:  
		    <select name="tipoSeguro">
        <% if (listaTipos != null) {
            for (TipoSeguros ts : listaTipos) { %>
                <option value="<%=ts.getIdTipo()%>"><%=ts.getDescirpcion()%></option>
        <% }} %>
    </select>
	<input type="submit" name="filtrar" value="Filtrar"> 
	</form>
	
		<%
	ArrayList<Seguros> listaU =null;
	if(request.getAttribute("listaU")!=null){
		
		listaU= (ArrayList<Seguros>)request.getAttribute("listaU");
	}
	
	
	%>
	
<table border="1">
  <tr>
    <th>idSeguro</th><th>descripcion</th><th>idTipo</th><th>costoContratacion</th><th>costoAsegurado</th>
  </tr>

<% 

if (listaU != null) {
  for (Seguros s : listaU) {
%>
  <tr>
    <td><%= s.getIdSeguros() %></td>
    <td><%= s.getDescripcion() %></td>
    <td><%= s.getIdTipo() %></td>
    <td><%= s.getCostoContratacion() %></td>
    <td><%= s.getCostoAsegurado() %></td>
  </tr>
<%
  }
}
%>

</body>
</html>