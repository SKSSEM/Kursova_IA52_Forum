package controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import dao.TopicDao;
import model.Topic;
import model.User;

@WebServlet("/forum")
public class ForumServlet extends HttpServlet {
    private TopicDao topicDao = new TopicDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Topic> topics = topicDao.findAll();
        request.setAttribute("topics", topics);
        request.getRequestDispatcher("/WEB-INF/views/forum.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("user");

        if (currentUser != null) {
            String title = request.getParameter("title");
            Topic newTopic = new Topic(0, title, currentUser.getUsername());
            topicDao.save(newTopic);
        }
        response.sendRedirect("forum");
    }
}