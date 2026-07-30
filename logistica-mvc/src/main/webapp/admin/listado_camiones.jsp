<%--
  Created by IntelliJ IDEA.
  User: anape
  Date: 10/13/2025
  Time: 10:58 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>ABM Camiones</title>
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
    <%--es lo mismo que el listado_chofer.jsp--%>
    <div class="d-flex justify-content-between align-items-center mb-4 border-bottom pb-3">
        <h1 class="text-primary">Gestión de Camiones</h1>
        <a href="${pageContext.request.contextPath}/AdminCamionServlet?action=altaForm" class="btn btn-success">
            Agregar Nuevo Camión
        </a>
    </div>

    <c:choose>
        <c:when test="${empty requestScope.camiones}">
            <div class="alert alert-info" role="alert">No hay camiones registrados en la flota.</div>
        </c:when>
        <c:otherwise>
            <table class="table table-striped table-hover shadow-sm">
                <thead class="bg-primary text-white">
                <tr>
                    <th>Dominio</th>
                    <th>Marca / Modelo</th>
                    <th>Capacidad Máx.</th>
                    <th>Consumo (L/km)</th>
                    <th>Tanque (L)</th>
                    <th>Acciones</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="c" items="${requestScope.camiones}">
                    <tr>
                        <td class="fw-bold"><c:out value="${c.dominio}" /></td>
                        <td><c:out value="${c.marca}" /> / <c:out value="${c.modelo}" /></td>
                        <td><c:out value="${c.toneladasMaximas}" /> ton.</td>
                        <td><c:out value="${c.consumoPorKm}" /></td>
                        <td><c:out value="${c.capacidadNafta}" /> L</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/AdminCamionServlet?action=modificarForm&id=${c.id}"
                               class="btn btn-sm btn-info text-white me-2">Modificar</a>
                            <button type="button"
                                    class="btn btn-sm btn-danger"
                                    onclick="confirmarEliminar(
                                            '${c.dominio}',
                                            '${pageContext.request.contextPath}/AdminCamionServlet?action=eliminar&id=${c.id}'
                                            )">
                                Eliminar
                            </button>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>

    <a href="${pageContext.request.contextPath}/admin/menu_admin.jsp" class="btn btn-secondary mt-3">Volver al Menú</a>
</div>
<%--mensaje de exito--%>
<c:if test="${not empty sessionScope.success}">
    <script>mostrarAlertaExito('Éxito', '${sessionScope.success}');</script>
    <c:remove var="success" scope="session" />
</c:if>

</body>
</html>