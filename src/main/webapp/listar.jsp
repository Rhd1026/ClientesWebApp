<%@ page import="java.util.List" %>
<%@ page import="com.empresa.clientesweb.modelo.Cliente" %>

<h2>Lista de Clientes</h2>

<table border="1">
<tr>
    <th>ID</th>
    <th>Nombre</th>
    <th>Correo</th>
    <th>Teléfono</th>
</tr>

<%
List<Cliente> lista = (List<Cliente>) request.getAttribute("clientes");

if(lista != null && !lista.isEmpty()){
    for(Cliente c : lista){
%>
<tr>
    <td><%= c.getId() %></td>
    <td><%= c.getNombre() %></td>
    <td><%= c.getCorreo() %></td>
    <td><%= c.getTelefono() %></td>
</tr>
<%
    }
} else {
%>
<tr>
    <td colspan="4">?? No hay clientes registrados</td>
</tr>
<%
}
%>

</table>

<br>
<a href="formulario.jsp">Nuevo Cliente</a>
