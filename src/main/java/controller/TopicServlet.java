package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import dao.TopicDao;
import model.Message;
import model.Topic;
import model.User;

@WebServlet("/topic")
public class TopicServlet extends HttpServlet {
    private TopicDao topicDao = new TopicDao();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Topic topic = topicDao.findById(id);

        if (topic != null) {
            request.setAttribute("topic", topic);
            request.getRequestDispatcher("/WEB-INF/views/topic.jsp").forward(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Тему не знайдено");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("user");

        int topicId = Integer.parseInt(request.getParameter("topicId"));
        String content = request.getParameter("content");

        if (currentUser != null && content != null && !content.trim().isEmpty()) {
            Message msg = new Message(0, content, currentUser.getUsername());
            topicDao.addMessageToTopic(topicId, msg);
        }
        response.sendRedirect("topic?id=" + topicId);
    }
}