<%--
  Created by IntelliJ IDEA.
  User: anape
  Date: 10/12/2025
  Time: 5:11 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Chofer | Mis Viajes</title>
  <%--Bootstrap--%>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
  <%--Sweetalert--%>
  <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
  <%--Mi archivo JavaScript funciones.js--%>
  <script src="${pageContext.request.contextPath}/js/funciones.js"></script>
</head>
<body class="bg-light">

<%-- forzar la redireccion si el usuario no es Chofer --%>
<%
  if (session.getAttribute("usuario") == null || !"chofer".equalsIgnoreCase((String)session.getAttribute("perfil"))) {
    response.sendRedirect(request.getContextPath() + "/LogoutServlet");
    return;
  }
%>

<c:set var="usuario" value="${sessionScope.usuario}" scope="request"/>

<div class="container mt-5">
  <div class="d-flex justify-content-between align-items-center mb-4 border-bottom pb-3">
    <h1 class="text-secondary">
      Bienvenido, <c:out value="${usuario.username}"/>
    </h1>
    <%--va al logout--%>
    <a href="${pageContext.request.contextPath}/LogoutServlet" class="btn btn-outline-danger">
      Cerrar Sesión
    </a>
  </div>

  <h3 class="mb-4">Gestión de Viajes Asignados</h3>
  <%--Tarjeta 1--%>
  <div class="row">
    <div class="col-md-6">
      <div class="card h-100 shadow-sm">
        <div class="card-body">
          <h5 class="card-title text-success">Mis Viajes</h5>
          <p class="card-text">Consulta y actualiza el estado de tus viajes (Pendiente, Iniciado, Finalizado).</p>
          <a href="${pageContext.request.contextPath}/ChoferViajeServlet?action=listado" class="btn btn-warning">
            Ver Todos Mis Viajes
          </a>
        </div>
      </div>
    </div>
  </div>
</div>

<%-- mensajes de exito o error (usando funciones.js) --%>
<c:if test="${not empty sessionScope.success}">
  <script>mostrarAlertaExito('Operación Exitosa', '${sessionScope.success}');</script>
  <c:remove var="success" scope="session" />
</c:if>
<c:if test="${not empty sessionScope.error}">
  <script>mostrarAlertaError('Error en Gestión', '${sessionScope.error}');</script>
  <c:remove var="error" scope="session" />
</c:if>

</body>
</html>