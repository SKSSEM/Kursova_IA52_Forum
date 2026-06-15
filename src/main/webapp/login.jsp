<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Вхід на форум</title>
</head>
<body>
<h2>Авторизація користувача</h2>

<%-- Вивід помилок (червоним) або успіху (зеленим) --%>
<p style="color: red;">${error}</p>
<p style="color: green;">${message}</p>

<form action="login" method="post">
    Логін: <input type="text" name="username" required><br><br>
    Пароль: <input type="password" name="password" required><br><br>
    <button type="submit">Увійти</button>
</form>

<br>
<p>Немає акаунту? <a href="register">Зареєструватися</a></p>
<a href="forum" style="text-decoration: none;">Продовжити як Гість</a>
</body>
</html>