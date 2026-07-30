<%--
  Created by IntelliJ IDEA.
  User: anape
  Date: 10/13/2025
  Time: 10:25 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Administración | Carga de Viaje</title>
    <%--Bootstrap--%>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
    <%--Sweetalert--%>
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
    <%--Mi archivo JavaScript funciones.js--%>
    <script src="${pageContext.request.contextPath}/js/funciones.js"></script>
</head>
<body class="bg-light">

<%-- forzar la redireccion si el usuario no es Admin --%>
<%
    if (session.getAttribute("usuario") == null || !"admin".equalsIgnoreCase((String) session.getAttribute("perfil"))) {
        System.out.println("se ejecuto");
        response.sendRedirect(request.getContextPath() + "/LogoutServlet");

        return;
    }
%>

<div class="container mt-5">
    <h3 class="mb-4 text-primary">Carga y Cálculo de Viajes</h3>
    <%--buscar chofer por dni--%>
    <div class="card shadow-sm mb-4">
        <div class="card-header bg-secondary text-white">1. Búsqueda de Chofer</div>
        <div class="card-body">

            <form method="GET" action="${pageContext.request.contextPath}/AdminViajeServlet">
                <%--campo aculto, para que el servlet sepa q hacer --%>
                <input type="hidden" name="action" value="buscarChofer">

                <div class="input-group">
                    <input type="text" name="dniBusqueda" class="form-control"
                           placeholder="Ingrese DNI del Chofer (Ej: 12345678)" required
                           value="${param.dniBusqueda}"><%--paraa q permanezca visible en el campo--%>
                    <button class="btn btn-primary" type="submit">Buscar Chofer</button>
                </div>
            </form>
        </div>
    </div>

    <%--form para cargar el viaje (solo visible si encuentra el chofer) --%>
    <c:if test="${not empty choferSeleccionado}">
        <div class="card shadow-lg">
            <div class="card-header bg-success text-white">2. Detalles y Asignación de Viaje</div>
            <div class="card-body">

                <h4>Chofer Asignado: ${choferSeleccionado.nombre} ${choferSeleccionado.apellido} (${choferSeleccionado.dni})</h4>
                <p class="text-muted">Categoría: ${choferSeleccionado.categoria.nombre} (Max: ${choferSeleccionado.categoria.toneladasMaximas} ton.)</p>
                <%--post para enviar los datos al servlet--%>
                <form method="POST" action="${pageContext.request.contextPath}/AdminViajeServlet">
                    <%--tmb oculto para mandar el id del chofer--%>
                    <input type="hidden" name="choferId" value="${choferSeleccionado.id}">

                    <div class="row mt-4">
                            <%-- origen y destino con drop down--%>
                        <div class="col-md-6 mb-3">
                            <label for="origenId" class="form-label">Origen</label>
                            <select class="form-select" id="origenId" name="origenId" required>
                                <option value="">-- Seleccionar Origen --</option>
                                <%--jstl para agregar los destinos al drop down--%>
                                <c:forEach var="dest" items="${requestScope.destinos}">
                                    <option value="${dest.id}">${dest.nombre}</option>
                                </c:forEach>
                            </select>
                        </div>
                        <div class="col-md-6 mb-3">
                            <label for="destinoId" class="form-label">Destino</label>
                            <select class="form-select" id="destinoId" name="destinoId" required>
                                <option value="">-- Seleccionar Destino --</option>
                                <c:forEach var="dest" items="${requestScope.destinos}">
                                    <option value="${dest.id}">${dest.nombre}</option>
                                </c:forEach>
                            </select>
                        </div>
                    </div>

                        <%-- drop down de camiones disponibles --%>
                    <div class="mb-4">
                        <label for="camionId" class="form-label">Camión Disponible (Autorizado)</label>
                        <select class="form-select" id="camionId" name="camionId" required>
                            <option value="">-- Seleccionar Camión --</option>
                            <%--si no hay camiones muestra mensaje--%>
                            <c:if test="${empty camionesDisponibles}">
                                <option value="" disabled>No hay camiones disponibles y autorizados para este chofer.</option>
                            </c:if>
                            <c:forEach var="camion" items="${requestScope.camionesDisponibles}">
                                <option value="${camion.id}">
                                    ${camion.dominio} - ${camion.marca} (${camion.toneladasMaximas} ton.)
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                    <%--envia el formulario--%>
                    <div class="d-grid gap-2">
                        <button type="submit" class="btn btn-success btn-lg">Calcular y Cargar Viaje</button>
                    </div>
                </form>
            </div>
        </div>
    </c:if>
    <%--vuelve al menu admin--%>
    <a href="${pageContext.request.contextPath}/admin/menu_admin.jsp" class="btn btn-secondary mt-3">Volver al Menú</a>
</div>

<%-- Bloque para mostrar mensajes de error (SweetAlert) --%>
<c:if test="${not empty requestScope.error}">
    <script>mostrarAlertaError('Error en Búsqueda', '${requestScope.error}');</script>
</c:if>
<%-- Bloque para mostrar mensajes de exito (SweetAlert) --%>
<c:if test="${not empty sessionScope.success}">
    <script>mostrarAlertaExito('Éxito', '${sessionScope.success}');</script>
    <c:remove var="success" scope="session" />
</c:if>

</body>
</html>