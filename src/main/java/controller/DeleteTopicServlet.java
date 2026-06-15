package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import dao.TopicDao;

@WebServlet("/delete-topic")
public class DeleteTopicServlet extends HttpServlet {
    private TopicDao topicDao = new TopicDao();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int topicId = Integer.parseInt(request.getParameter("topicId"));
        topicDao.deleteTopic(topicId);
        response.sendRedirect("forum");
    }
}