<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Logística - Iniciar Sesión</title>
    <%--Bootstrap--%>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
    <%--Sweetalert--%>
    <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
    <%--Mi archivo JavaScript funciones.js--%>
    <script src="${pageContext.request.contextPath}/js/funciones.js"></script>
</head>
<body class="bg-light"><%--color de fondo--%>

<div class="container d-flex justify-content-center align-items-center vh-100"><%--q quede centrado--%>
    <div class="card p-4 shadow-lg" style="width: 25rem;"><%--recuadro tarjeta formulario--%>
        <div class="card-body">
            <h2 class="card-title text-center mb-4 text-primary">Sistema de Logística</h2>
            <%--envia datos del form al LoginServlet, peticion HTTP (POST)--%>
            <form action="LoginServlet" method="POST">
                <%--Campo usuario (obligatorios ambos)--%>
                <div class="mb-3">
                    <label for="username" class="form-label">Usuario</label>
                    <input type="text" name="username" class="form-control" id="username" required>
                </div>
                <%--Campo contra--%>
                <div class="mb-3">
                    <label for="password" class="form-label">Contraseña</label>
                    <input type="password" name="password" class="form-control" id="password" required>
                </div>
                <%--boton submit--%>
                <div class="d-grid mt-4">
                    <button type="submit" class="btn btn-success btn-lg">Iniciar Sesión</button>
                </div>

            </form>
        </div>
    </div>
</div>

<%-- Bloque para mostrar errores (llama a funciones.js) --%>
<c:if test="${not empty error}"> <%--atributo error del request, si hay error muestro alerta--%>
    <script>
        // llama a la funcion de funciones.js
        mostrarAlertaError('Error de Autenticación', '${error}');
    </script>
    <c:remove var="error" scope="request" /><%--elimino el atributo para que no siga apareciendo--%>
</c:if>

</body>
</html>