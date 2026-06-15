<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Реєстрація на форумі</title>
</head>
<body>
<h2>Створення нового акаунту</h2>

<%-- Повідомлення про помилку, якщо логін зайнятий --%>
<p style="color: red;">${error}</p>

<form action="register" method="post">
    Придумайте логін: <input type="text" name="username" required><br><br>
    Придумайте пароль: <input type="password" name="password" required><br><br>
    <button type="submit">Зареєструватися</button>
</form>

<br>
<a href="login.jsp" style="text-decoration: none;">← Повернутися до входу</a>
</body>
</html>