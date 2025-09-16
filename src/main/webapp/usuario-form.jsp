<%-- 
    Document   : usuario-form
    Created on : 16 set. 2025, 16:28:58
    Author     : Docente
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
    <head>
        <title>Formulario Usuario</title>
        <%@include file="WEB-INF/jspf/head-urls.jspf" %>
    </head>
    <body>
        <%@include file="WEB-INF/jspf/menu.jspf" %>
        <h2>
            <c:choose>
                <c:when test="${usuario != null}">Editar Usuario</c:when>
                <c:otherwise>Nuevo Usuario</c:otherwise>
            </c:choose>
        </h2>

        <form action="usuario" method="post">
            <c:if test="${usuario != null}">
                <input type="hidden" name="id" value="${usuario.id}" />
            </c:if>
            <div class="mb-3">
                <label for="exampleFormControlInput1" class="form-label">Nombre</label>
                <input type="text" class="form-control" name="nombre" value="${usuario != null ? usuario.nombre : ''}" required >
            </div>
                <div class="mb-3">
                <label for="exampleFormControlInput1" class="form-label">Email</label>
                <input type="email" class="form-control" name="email" value="${usuario != null ? usuario.email : ''}" required>
            </div>      

            <input type="submit" value="Guardar" class="btn btn-primary"/>
            <a href="usuario?action=list" class="btn btn-default">Cancelar</a>
        </form>
        <%@include file="WEB-INF/jspf/footer.jspf" %>
    </body>
</html>
