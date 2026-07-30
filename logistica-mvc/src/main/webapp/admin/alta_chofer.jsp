<%--
  Created by IntelliJ IDEA.
  User: anape
  Date: 10/13/2025
  Time: 9:51 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Alta de Nuevo Chofer</title>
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
    <div class="border-bottom pb-3 mb-4">
        <h1 class="text-success">Nuevo Chofer y Usuario</h1>
    </div>

    <form action="${pageContext.request.contextPath}/AdminChoferServlet" method="POST">
        <input type="hidden" name="action" value="agregar">
        <%--Tarjeta 1: para datos personales--%>
        <div class="card p-4 shadow-sm mb-4">
            <h5 class="card-title text-success mb-3">Datos Personales del Chofer</h5>

            <div class="row">
                <div class="col-md-4 mb-3">
                    <label for="dni" class="form-label">DNI</label>
                    <input type="text" class="form-control" id="dni" name="dni" required maxlength="10">
                </div>
                <div class="col-md-4 mb-3">
                    <label for="nombre" class="form-label">Nombre</label>
                    <input type="text" class="form-control" id="nombre" name="nombre" required>
                </div>
                <div class="col-md-4 mb-3">
                    <label for="apellido" class="form-label">Apellido</label>
                    <input type="text" class="form-control" id="apellido" name="apellido" required>
                </div>
            </div>

            <div class="row">
                <div class="col-md-6 mb-3">
                    <label for="fechaNacimiento" class="form-label">Fecha de Nacimiento</label>
                    <input type="date" class="form-control" id="fechaNacimiento" name="fechaNacimiento" required>
                </div>
                <div class="col-md-6 mb-3">
                    <label for="telefono" class="form-label">Teléfono Celular</label>
                    <input type="text" class="form-control" id="telefono" name="telefono" required>
                </div>
            </div>
            <%--drop down de categorias--%>
            <div class="mb-3">
                <label for="categoriaId" class="form-label">Categoría de Licencia</label>
                <select class="form-select" id="categoriaId" name="categoriaId" required>
                    <option value="">-- Seleccionar Categoría --</option>
                    <c:forEach var="cat" items="${requestScope.categorias}">
                        <option value="${cat.id}">
                            <c:out value="${cat.nombre}" /> (Max: ${cat.toneladasMaximas} ton.)
                        </option>
                    </c:forEach>
                </select>
            </div>

        </div>
        <%--Tarjeta 2: datos de usuario del chofer--%>
        <div class="card p-4 shadow-sm mb-4">
            <h5 class="card-title text-secondary mb-3">Datos de Acceso (Usuario)</h5>

            <div class="row">
                <div class="col-md-6 mb-3">
                    <label for="username" class="form-label">Username (Acceso)</label>
                    <input type="text" class="form-control" id="username" name="username" required>
                </div>
                <div class="col-md-6 mb-3">
                    <label for="password" class="form-label">Password</label>
                    <input type="password" class="form-control" id="password" name="password" required>
                </div>
            </div>
        </div>
        <%--mando al servlet en submit--%>
        <div class="d-grid gap-2 mt-4">
            <button type="submit" class="btn btn-success btn-lg">Registrar Chofer</button>
        </div>
        <%--vuelve a la lista de choferes sin mandar el form--%>
        <a href="${pageContext.request.contextPath}/AdminChoferServlet?action=listado" class="btn btn-secondary mt-3">Volver al Listado</a>

    </form>
</div>

<%-- Bloque para mostrar mensajes de error --%>
<c:if test="${not empty sessionScope.error}">
    <script>
        mostrarAlertaError('Error de Carga', '${sessionScope.error}');
    </script>
    <c:remove var="error" scope="session" />
</c:if>

</body>
</html>