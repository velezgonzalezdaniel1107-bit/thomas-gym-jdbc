<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="Miembro" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Miembros - Thomas Gym</title>
</head>
<body>
  <h1>Miembros registrados - Thomas Gym</h1>
  <a href="index.html">Volver al formulario</a>
  <hr>

  <%
    String filtro = (String) request.getAttribute("planFiltro");
    if (filtro != null && !filtro.trim().isEmpty()) {
  %>
    <p>Filtro aplicado (GET): <b><%= filtro %></b></p>
  <%
    }
    List<Miembro> miembros = (List<Miembro>) request.getAttribute("miembros");
  %>

  <table border="1" cellpadding="5">
    <tr>
      <th>ID</th>
      <th>Nombre</th>
      <th>Plan</th>
    </tr>
    <%
      if (miembros != null && !miembros.isEmpty()) {
        for (Miembro m : miembros) {
    %>
      <tr>
        <td><%= m.getId() %></td>
        <td><%= m.getNombre() %></td>
        <td><%= m.getPlan() %></td>
      </tr>
    <%
        }
      } else {
    %>
      <tr>
        <td colspan="3">No hay miembros para mostrar.</td>
      </tr>
    <%
      }
    %>
  </table>
</body>
</html>