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
    <title>Alta Camión</title>
    <%--Bootstrap--%>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
    <%--Sweetalert--%>
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
    <%--Mi archivo JavaScript funciones.js--%>
    <script src="${pageContext.request.contextPath}/js/funciones.js"></script>
</head>
<body>
<%--guardo el camion--%>
<c:set var="camion" value="${requestScope.camion}"/>
<%--variable para saber si la accion es modificar o alta--%>
<c:set var="isModificar" value="${not empty camion}" />

<div class="container mt-5">
    <div class="card shadow-lg mx-auto" style="max-width: 600px;">
        <div class="card-header bg-primary text-white">
            <%--es como un if, si modificar verdadero muestra un titulo, sino otro--%>
            <h4 class="mb-0">${isModificar ? 'Modificar Camión: ' : 'Alta de Nuevo Camión'}</h4>
        </div>
        <div class="card-body">

            <form method="POST" action="${pageContext.request.contextPath}/AdminCamionServlet">
                <%--tmb if para el formulario segun si modificar es verdadero o falso--%>
                <%--campo oculto si modificar verdadero--%>
                <input type="hidden" name="action" value="${isModificar ? 'modificar' : 'agregar'}">
                <c:if test="${isModificar}">
                    <input type="hidden" name="id" value="${camion.id}">
                </c:if>

                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label for="dominio" class="form-label">Dominio</label>
                        <%-- de solo lectura--%>
                        <input type="text" class="form-control" id="dominio" name="dominio" required maxlength="10"
                               value="${camion.dominio}" ${isModificar ? 'readonly' : ''}>
                    </div>
                    <div class="col-md-6 mb-3">
                        <label for="marca" class="form-label">Marca</label>
                        <input type="text" class="form-control" id="marca" name="marca" required
                               value="${camion.marca}">
                    </div>
                </div>

                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label for="modelo" class="form-label">Modelo</label>
                        <input type="text" class="form-control" id="modelo" name="modelo" required
                               value="${camion.modelo}">
                    </div>
                    <div class="col-md-6 mb-3">
                        <label for="toneladasMaximas" class="form-label">Capacidad Máx. (Toneladas)</label>
                        <input type="number" class="form-control" id="toneladasMaximas" name="toneladasMaximas" required step="0.1" min="0"
                               value="${camion.toneladasMaximas}">
                    </div>
                </div>

                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label for="capacidadNafta" class="form-label">Capacidad Tanque (Litros)</label>
                        <input type="number" class="form-control" id="capacidadNafta" name="capacidadNafta" required min="1"
                               value="${camion.capacidadNafta}">
                    </div>
                    <div class="col-md-6 mb-3">
                        <label for="consumoPorKm" class="form-label">Consumo (Litros por Km)</label>
                        <input type="number" class="form-control" id="consumoPorKm" name="consumoPorKm" required step="0.01" min="0"
                               value="${camion.consumoPorKm}">
                    </div>
                </div>

                <div class="d-grid gap-2 mt-4">
                    <button type="submit" class="btn btn-primary btn-lg">
                        ${isModificar ? 'Guardar Cambios' : 'Registrar Camión'}
                    </button>
                    <a href="${pageContext.request.contextPath}/AdminCamionServlet?action=listado" class="btn btn-secondary">Volver al Listado</a>
                </div>
            </form>
        </div>
    </div>
</div>

<%-- mensajes de error --%>
<c:if test="${not empty sessionScope.error}">
    <script>
        mostrarAlertaError('Error de Carga', '${sessionScope.error}');
    </script>
    <c:remove var="error" scope="session" />
</c:if>
</body>
</html>