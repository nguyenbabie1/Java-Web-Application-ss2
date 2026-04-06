<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%-- Trang report sinh viên --%>

<html>
<head>
    <title>Student Report</title>
</head>
<body>

<h2>Danh sách sinh viên</h2>

<table border="1">
    <tr>
        <th>Name</th>
        <th>Score</th>
        <th>Status</th>
    </tr>

    <c:forEach var="student" items="${students}">
        <tr>
            <td>
                <c:out value="${student.name}" />
            </td>
            <td>
                <c:out value="${student.score}" />
            </td>
            <td>
                <c:choose>
                    <c:when test="${student.score >= 5}">
                        Pass
                    </c:when>
                    <c:otherwise>
                        Fail
                    </c:otherwise>
                </c:choose>
            </td>
        </tr>
    </c:forEach>

</table>

</body>
</html>