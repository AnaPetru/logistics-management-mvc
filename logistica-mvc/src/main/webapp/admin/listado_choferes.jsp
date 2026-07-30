<%--
  Created by IntelliJ IDEA.
  User: anape
  Date: 10/13/2025
  Time: 9:50 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>ABM Choferes</title>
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
    <%--boton le manda al servlet para ir a alta_chofer--%>
    <div class="d-flex justify-content-between align-items-center mb-4 border-bottom pb-3">
        <h1 class="text-primary">Gestión de Choferes</h1>
        <a href="${pageContext.request.contextPath}/AdminChoferServlet?action=altaForm" class="btn btn-success">
            Nuevo Chofer
        </a>
    </div>
    <%--choose = if else--%>
    <c:choose>
        <%--condicion (si no hay choferes muestra mensaje)--%>
        <c:when test="${empty requestScope.choferes}">
            <div class="alert alert-info" role="alert">
                No hay choferes registrados en el sistema.
            </div>
        </c:when>
        <%--else (muesatra listado de choferes)--%>
        <c:otherwise>
            <table class="table table-striped table-hover shadow-sm">
                <thead class="bg-primary text-white">
                <tr>
                    <th>DNI</th>
                    <th>Nombre Completo</th>
                    <th>Fecha Nac.</th>
                    <th>Teléfono</th>
                    <th>Categoría</th>
                    <th>Usuario</th>
                    <th>Acciones</th>
                </tr>
                </thead>
                <tbody>
                <%--for each para armar la tabla--%>
                <c:forEach var="c" items="${requestScope.choferes}">
                    <tr>
                        <td><c:out value="${c.dni}" /></td>
                        <td><c:out value="${c.apellido}, ${c.nombre}" /></td>
                        <td><c:out value="${c.fechaNacimiento}" /></td>
                        <td><c:out value="${c.telefono}" /></td>
                        <td>
                            <span class="badge bg-secondary">
                                <c:out value="${c.categoria.nombre}" />
                            </span>
                        </td>
                        <td>
                            <c:out value="${c.usuario.username}" />
                        </td>
                        <%--acciones sobre ese chofer, modificar o eliminar--%>
                        <td>
                            <%--lleva al form para modificar--%>
                            <a href="${pageContext.request.contextPath}/AdminChoferServlet?action=modificarForm&id=${c.id}"
                               class="btn btn-sm btn-info text-white me-2">
                                Modificar
                            </a>
                                <%--elimina el chofer con una funcion js--%>
                                <button type="button" class="btn btn-sm btn-danger"
                                        onclick="confirmarEliminar('${c.apellido}, ${c.nombre}',
                                                '${pageContext.request.contextPath}/AdminChoferServlet?action=eliminar&id=${c.id}')">
                                    Eliminar
                                </button>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
    <%--boton para volver al menu admin--%>
    <a href="${pageContext.request.contextPath}/admin/menu_admin.jsp" class="btn btn-secondary mt-3">Volver al Menú</a>
</div>

<%-- mensajes de exito --%>
<c:if test="${not empty sessionScope.success}">
    <script>
        mostrarAlertaExito('Operación Exitosa', '${sessionScope.success}');
    </script>
    <c:remove var="success" scope="session" />
</c:if>
<%-- mensaje de exito --%>
<c:if test="${not empty sessionScope.error}">
    <script>
        mostrarAlertaError('Error en la Operación', '${sessionScope.error}');
    </script>
    <c:remove var="error" scope="session" />
</c:if>


</body>
</html>