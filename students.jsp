<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student list</title>
</head>
<body>
    <h2>Student list</h2>

    <h3>1. Expression Language</h3>
    <p>Valeur du parametre name : ${param.name}</p>

    <h3>2. c:if et c:out</h3>
    <c:if test="${empty param.name}">
        <p>Aucun nom n'a ete fourni.</p>
    </c:if>
    <c:if test="${not empty param.name}">
        <p>Nom fourni : <c:out value="${param.name}" /></p>
    </c:if>

    <h3>3. c:forEach : nombres de 1 a 5</h3>
    <c:forEach var="i" begin="1" end="5">
        <c:out value="${i}" />
    </c:forEach>

    <h3>4. c:set</h3>
    <c:set var="message" value="Bienvenue a StudentWeb" />
    <p>Variable stockee : <c:out value="${message}" /></p>
</body>
</html>