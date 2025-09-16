<%-- 
    Document   : index
    Created on : 16 set. 2025, 15:51:16
    Author     : Docente
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Gestión de Usuarios</title>
    <%@include file="WEB-INF/jspf/head-urls.jspf" %>
</head>
<body>
    <%@include file="WEB-INF/jspf/menu.jspf" %>

    <h2>Lista de Usuarios</h2>

    <a href="usuario?action=new" class="btn btn-success"><i class="fa-solid fa-plus"></i> Nuevo Usuario</a>
    <br/><br/>

    <table class="table">
        <tr>
            <th>ID</th><th>Nombre</th><th>Email</th><th>Acciones</th>
        </tr>
        <c:forEach var="u" items="${usuarios}">
            <tr>
                <td>${u.id}</td>
                <td>${u.nombre}</td>
                <td>${u.email}</td>
                <td>
                    <a href="usuario?action=edit&id=${u.id}" class="btn btn-warning"><i class="fa-solid fa-pen-to-square"></i></a>
                    <a href="usuario?action=delete&id=${u.id}" 
                       onclick="return confirm('¿Seguro que deseas eliminar?')" class="btn btn-danger"><i class="fa-solid fa-trash"></i></a>
                </td>
            </tr>
        </c:forEach>
    </table>
    <%@include file="WEB-INF/jspf/footer.jspf" %>
    </body>
</html>
