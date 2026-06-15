<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title><c:out value="${topic.title}"/></title>
    <style>
        body { font-family: Arial, sans-serif; padding: 20px; }
        .msg { border-bottom: 1px solid #ddd; padding: 10px 0; }
        .author { color: #0056b3; }
    </style>
</head>
<body>
<a href="forum" style="text-decoration: none;">← Повернутися до списку тем</a>
<h2><c:out value="${topic.title}"/></h2>
<p>Автор теми: <b class="author"><c:out value="${topic.authorName}"/></b></p>
<hr>

<h3>Обговорення:</h3>
<c:forEach var="msg" items="${topic.messages}">
    <div class="msg">
        <b class="author"><c:out value="${msg.authorName}"/>:</b>
        <p style="margin: 5px 0;"><c:out value="${msg.content}"/></p>
    </div>
</c:forEach>

<br>
<c:choose>
    <c:when test="${not empty sessionScope.user}">
        <form action="topic" method="post">
            <input type="hidden" name="topicId" value="${topic.id}">
            <textarea name="content" rows="4" cols="50" placeholder="Напишіть свою відповідь тут..." required></textarea><br><br>
            <button type="submit">Відправити повідомлення</button>
        </form>
    </c:when>
    <c:otherwise>
        <p><a href="login.jsp">Увійдіть</a>, щоб залишити коментар.</p>
    </c:otherwise>
</c:choose>
</body>
</html>