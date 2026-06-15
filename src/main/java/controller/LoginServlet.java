package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import dao.UserDao;
import model.User;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String uname = request.getParameter("username");
        String pass = request.getParameter("password");

        UserDao dao = new UserDao();
        User user = dao.loginUser(uname, pass);

        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            response.sendRedirect("forum");
        } else {
            request.setAttribute("error", "Невірний логін або пароль. Спробуйте ще раз.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}