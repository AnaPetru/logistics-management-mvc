<%--
  Created by IntelliJ IDEA.
  User: anape
  Date: 10/13/2025
  Time: 11:17 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %> <%--para funcion fn:length()--%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Autorizaciones de Camiones</title>
    <%--Bootstrap--%>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
    <%--Sweetalert--%>
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
    <%--Mi archivo JavaScript funciones.js--%>
    <script src="${pageContext.request.contextPath}/js/funciones.js"></script>
</head>
<body>

<c:set var="chofer" value="${requestScope.chofer}" />
<c:set var="relaciones" value="${requestScope.relacionesExistentes}" />
<c:set var="camiones" value="${requestScope.todosLosCamiones}" />

<div class="container mt-5">
    <h3 class="mb-4 text-primary">Autorizaciones para: ${chofer.apellido}, ${chofer.nombre}</h3>

    <div class="card shadow-sm mb-5">
        <div class="card-header bg-success text-white">1. Autorizar Nuevo Camión</div>
        <div class="card-body">
            <form method="POST" action="${pageContext.request.contextPath}/AdminChoferCamionServlet">
                <input type="hidden" name="action" value="autorizar">
                <input type="hidden" name="choferId" value="${chofer.id}">

                <div class="row">
                    <div class="col-md-9 mb-3">
                        <label for="camionId" class="form-label">Seleccionar Camión</label>
                        <select class="form-select" id="camionId" name="camionId" required>
                            <option value="">-- Seleccionar Camión --</option>
                            <%--drop down de camiones--%>
                            <c:forEach var="c" items="${camiones}">
                                <option value="${c.id}">
                                        ${c.dominio} - ${c.marca} (${c.toneladasMaximas} ton.)
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="col-md-3 mb-3 d-grid align-self-end">
                        <button type="submit" class="btn btn-success">Autorizar</button>
                    </div>
                </div>
            </form>
        </div>
    </div>
    <%--fn:length(relaciones) cuenta cuantos elementos hay en la lista relaciones--%>
    <h5 class="mb-3">Camiones Autorizados Actualmente (${fn:length(relaciones)})</h5>

    <c:choose>
        <c:when test="${empty relaciones}">
            <div class="alert alert-warning">Este chofer no tiene camiones autorizados.</div>
        </c:when>
        <c:otherwise>
            <table class="table table-striped table-hover shadow-sm">
                <thead class="bg-secondary text-white">
                <tr>
                    <th>Dominio</th>
                    <th>Marca / Modelo</th>
                    <th>Capacidad</th>
                    <th>Acción</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="rel" items="${relaciones}">
                    <tr>
                        <td>${rel.camion.dominio}</td>
                        <td>${rel.camion.marca} / ${rel.camion.modelo}</td>
                        <td>${rel.camion.toneladasMaximas} ton.</td>
                        <td>
                            <%--llama a la funcion js--%>
                            <button type="button" class="btn btn-sm btn-danger"
                                    onclick="confirmarAccion('¿Revocar Autorización?','Se revocará la autorización para el camión ${rel.camion.dominio}.',
                                            '${pageContext.request.contextPath}/AdminChoferCamionServlet?action=revocar&choferId=${chofer.id}&camionId=${rel.camion.id}')">
                                Revocar
                            </button>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>

    <a href="${pageContext.request.contextPath}/AdminChoferCamionServlet?action=listado" class="btn btn-secondary mt-3">Volver a Choferes</a>
</div>

<%-- mensajes de error y exito --%>
<c:if test="${not empty sessionScope.error}">
    <script>
        mostrarAlertaError('Error en Autorización', '${sessionScope.error}');
    </script>
    <c:remove var="error" scope="session" />
</c:if>

<c:if test="${not empty sessionScope.success}">
    <script>
        mostrarAlertaExito('Éxito', '${sessionScope.success}');
    </script>
    <c:remove var="success" scope="session" />
</c:if>

</body>
</html>