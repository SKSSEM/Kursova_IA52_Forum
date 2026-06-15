package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import dao.UserDao;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private UserDao userDao = new UserDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Якщо просто перейшли за посиланням - показуємо сторінку реєстрації
        request.getRequestDispatcher("register.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String uname = request.getParameter("username");
        String pass = request.getParameter("password");

        // Намагаємося зареєструвати
        boolean success = userDao.registerUser(uname, pass);

        if (success) {
            request.setAttribute("message", "Реєстрація успішна! Тепер ви можете увійти.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Користувач з таким логіном вже існує! Придумайте інший.");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}