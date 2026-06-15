<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Головна - Веб-форум</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 20px; }
        .topic-card { border: 1px solid #ccc; padding: 15px; margin-bottom: 10px; border-radius: 5px; background-color: #f9f9f9;}
    </style>
</head>
<body>
<h2>Список тем обговорення</h2>

<c:choose>
    <c:when test="${not empty sessionScope.user}">
        <p>Вітаємо, <b><c:out value="${sessionScope.user.username}"/></b>! <a href="logout">Вийти з акаунту</a></p>

        <form action="forum" method="post">
            <input type="text" name="title" placeholder="Назва нової теми..." required style="width: 300px;">
            <button type="submit">Створити тему</button>
        </form>
        <br>
    </c:when>
    <c:otherwise>
        <p><a href="login.jsp">Увійдіть в систему</a>, щоб створювати нові теми.</p>
    </c:otherwise>
</c:choose>

<c:forEach var="topic" items="${topics}">
    <div class="topic-card">
        <h3><a href="topic?id=${topic.id}"><c:out value="${topic.title}"/></a></h3>
        <p>Автор: <b><c:out value="${topic.authorName}"/></b> | Повідомлень у темі: ${topic.messages.size()}</p>
    </div>
</c:forEach>
</body>
</html>