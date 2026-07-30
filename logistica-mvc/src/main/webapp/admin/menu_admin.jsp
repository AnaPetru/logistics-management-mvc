<%--
  Created by IntelliJ IDEA.
  User: anape
  Date: 10/12/2025
  Time: 5:05 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Administración | Menú Principal</title>
    <%--Bootstrap--%>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
    <%--Sweetalert--%>
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
    <%--Mi archivo JavaScript funciones.js--%>
    <script src="${pageContext.request.contextPath}/js/funciones.js"></script>
</head>
<body class="bg-light">

<%-- redireccionamiento para que no pueda ingresar al menu de admin editando el url --%>
<%
    if (session.getAttribute("usuario") == null || !"admin".equalsIgnoreCase((String) session.getAttribute("perfil"))) {
        System.out.println("llego al menu_admin.jsp");
        response.sendRedirect(request.getContextPath() + "/LogoutServlet");
        return;
    }
%>
<%--copio el usuario de la sessionScope a otra varible, para q sea mas facil--%>
<c:set var="usuario" value="${sessionScope.usuario}" scope="request"/>

<div class="container mt-5">
    <div class="d-flex justify-content-between align-items-center mb-4 border-bottom pb-3">
        <h1 class="text-primary">
            Menú de Administración
        </h1>
        <%--cerrar sesion lleva al logout--%>
        <a href="${pageContext.request.contextPath}/LogoutServlet" class="btn btn-outline-danger">
            Cerrar Sesión
        </a>
    </div>

    <h3 class="mb-4">Funciones del Administrador</h3>

    <div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 g-4">

        <%-- Tarjeta 1: Carga de Viaje --%>
        <div class="col">
            <div class="card h-100 shadow-sm">
                <div class="card-body">
                    <h5 class="card-title text-success">Cargar y Calcular Viaje</h5>
                    <p class="card-text">Designar chofer (buscar por DNI), camión, origen/destino y calcular tiempo/tanques.</p>
                    <%--me llave a AdminViajeServlet (el url tiene condicional segun la action) --%>
                    <a href="${pageContext.request.contextPath}/AdminViajeServlet?action=cargarForm" class="btn btn-success">
                        Nueva Carga
                    </a>
                </div>
            </div>
        </div>

        <%-- Tarjeta 2: ABM Choferes --%>
        <div class="col">
            <div class="card h-100 shadow-sm">
                <div class="card-body">
                    <h5 class="card-title">Gestión ABM Choferes</h5>
                    <p class="card-text">Altas, bajas y modificaciones de datos del personal de choferes.</p>
                    <a href="${pageContext.request.contextPath}/AdminChoferServlet?action=listado" class="btn btn-primary">
                        Gestionar Choferes
                    </a>
                </div>
            </div>
        </div>

        <%-- Tarjeta 3: ABM Camiones --%>
        <div class="col">
            <div class="card h-100 shadow-sm">
                <div class="card-body">
                    <h5 class="card-title">Gestión ABM Camiones</h5>
                    <p class="card-text">Altas, bajas y modificaciones de los camiones.</p>
                    <a href="${pageContext.request.contextPath}/AdminCamionServlet?action=listado" class="btn btn-primary">
                        Gestionar Camiones
                    </a>
                </div>
            </div>
        </div>

        <%-- Tarjeta 4: Gestion de Autorizaciones (Chofer-Camion) --%>
        <div class="col">
            <div class="card h-100 shadow-sm">
                <div class="card-body">
                    <h5 class="card-title">Autorización Chofer/Camión</h5>
                    <p class="card-text">Asignar qué camiones están autorizado a manejar cada chofer.</p>
                    <a href="${pageContext.request.contextPath}/AdminChoferCamionServlet?action=listado" class="btn btn-info text-white">
                        Gestionar Autorizaciones
                    </a>
                </div>
            </div>
        </div>

    </div>
</div>

<%-- mensajes de exito (usando funciones.js) --%>
<c:if test="${not empty sessionScope.success}">
    <script>mostrarAlertaExito('Operación Exitosa', '${sessionScope.success}');</script>
    <c:remove var="success" scope="session" />
</c:if>
<%-- mensajes de error (usando funciones.js) --%>
<c:if test="${not empty sessionScope.error}">
    <script>mostrarAlertaError('Error en Gestión', '${sessionScope.error}');</script>
    <c:remove var="error" scope="session" />
</c:if>

</body>
</html>