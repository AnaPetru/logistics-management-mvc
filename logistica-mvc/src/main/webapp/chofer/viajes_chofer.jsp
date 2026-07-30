<%--
  Created by IntelliJ IDEA.
  User: anape
  Date: 10/14/2025
  Time: 12:10 PM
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
    if (session.getAttribute("usuario") == null || !"Chofer".equalsIgnoreCase((String)session.getAttribute("perfil"))) {
        response.sendRedirect(request.getContextPath() + "/LogoutServlet");
        return;
    }
%>

<div class="container mt-5">
    <h3 class="mb-4 text-secondary">Mis Viajes Pendientes e Iniciados</h3>

    <c:choose>
        <c:when test="${empty requestScope.viajes}">
            <div class="alert alert-info" role="alert">
                No tienes viajes pendientes o en curso asignados.
            </div>
        </c:when>
        <c:otherwise>
            <table class="table table-striped table-hover shadow-sm">
                <thead class="bg-secondary text-white">
                <tr>
                    <th>Origen</th>
                    <th>Destino</th>
                    <th>Camión (Dominio)</th>
                    <th>Distancia (km)</th>
                    <th>Tiempo Est. (días)</th>
                    <th>Estado Actual</th>
                    <th>Acción</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="v" items="${requestScope.viajes}">
                    <tr>
                        <td><c:out value="${v.origen.nombre}" /></td>
                        <td><c:out value="${v.destino.nombre}" /></td>
                        <td><c:out value="${v.camion.dominio}" /></td>
                        <td><c:out value="${v.distancia}" /> km</td>
                        <td><c:out value="${v.tiempoEstimadoDias}" /></td>
                        <td><span class="badge ${v.estado eq 'Pendiente' ? 'bg-warning' : 'bg-success'}">${v.estado}</span></td>
                        <td>
                            <c:choose>
                                <c:when test="${v.estado eq 'Pendiente'}">
                                    <button type="button" class="btn btn-sm btn-success"
                                            onclick="confirmarCambioEstado(
                                                ${v.id},
                                                    'iniciar',
                                                    '${v.origen.nombre} a ${v.destino.nombre}',
                                                    '${pageContext.request.contextPath}/ChoferViajeServlet'
                                                    )">
                                        Iniciar Viaje
                                    </button>
                                </c:when>
                                <c:when test="${v.estado eq 'Iniciado'}">
                                    <button type="button" class="btn btn-sm btn-danger"
                                            onclick="confirmarCambioEstado(
                                                ${v.id},
                                                    'finalizar',
                                                    '${v.origen.nombre} a ${v.destino.nombre}',
                                                    '${pageContext.request.contextPath}/ChoferViajeServlet'
                                                    )">
                                        Finalizar Viaje
                                    </button>
                                </c:when>
                                <c:otherwise>
                                    <span class="text-muted">Completado</span>
                                </c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>

    <a href="${pageContext.request.contextPath}/chofer/menu_chofer.jsp" class="btn btn-secondary mt-3">Volver al Menú</a>
</div>

<%-- Bloque para mostrar mensajes de éxito/error --%>
<c:if test="${not empty sessionScope.success}">
    <script>mostrarAlertaExito('Éxito', '${sessionScope.success}');</script>
    <c:remove var="success" scope="session" />
</c:if>
<c:if test="${not empty sessionScope.error}">
    <script>mostrarAlertaError('Error en Gestión', '${sessionScope.error}');</script>
    <c:remove var="error" scope="session" />
</c:if>

</body>
</html>