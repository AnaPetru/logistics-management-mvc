<%--
  Created by IntelliJ IDEA.
  User: anape
  Date: 10/13/2025
  Time: 11:16 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Gestión de Autorizaciones</title>
  <%--Bootstrap--%>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
  <%--Sweetalert--%>
  <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
  <%--Mi archivo JavaScript funciones.js--%>
  <script src="${pageContext.request.contextPath}/js/funciones.js"></script>
</head>
<body>

<div class="container mt-5">
  <h3 class="mb-4 text-primary">Seleccione Chofer para Autorizar Camiones</h3>

  <table class="table table-striped table-hover shadow-sm">
    <thead class="bg-primary text-white">
    <tr>
      <th>DNI</th>
      <th>Nombre Completo</th>
      <th>Categoría</th>
      <th>Acción</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="c" items="${requestScope.choferes}">
      <tr>
        <td><c:out value="${c.dni}" /></td>
        <td><c:out value="${c.apellido}, ${c.nombre}" /></td>
        <td><c:out value="${c.categoria.nombre}" /></td>
        <td>
          <%--mendando el id del chofer seleccionado--%>
          <a href="${pageContext.request.contextPath}/AdminChoferCamionServlet?action=verAutorizaciones&choferId=${c.id}"
             class="btn btn-sm btn-info text-white">
            Gestionar Camiones
          </a>
        </td>
      </tr>
    </c:forEach>
    </tbody>
  </table>

  <a href="${pageContext.request.contextPath}/admin/menu_admin.jsp" class="btn btn-secondary mt-3">Volver al Menú</a>
</div>

</body>
</html>