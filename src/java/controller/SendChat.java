/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import entity.Chat;
import entity.Chat_Status;
import entity.User;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.HibernateUtil;
import netscape.javascript.JSObject;
import org.hibernate.Session;

/**
 *
 * @author HIRUWA
 */
@WebServlet(name = "SendChat", urlPatterns = {"/SendChat"})
public class SendChat extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Gson gson = new Gson();
        JsonObject responesJson = new JsonObject();
        responesJson.addProperty("success", false);
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        //get parameters
        String logged_user_id = request.getParameter("logged_user_id");
        String other_user_id = request.getParameter("other_user_id");
        String message = request.getParameter("message");

        // get logged user
        User logged_user = (User) session.get(User.class, Integer.parseInt(logged_user_id));

        // get other user
        User other_user = (User) session.get(User.class, Integer.parseInt(other_user_id));

        //save chat
        Chat chat = new Chat();
        
        //get chat status 5 = Unseen
        Chat_Status chat_Status = (Chat_Status) session.get(Chat_Status.class, 2);
        chat.setChat_status(chat_Status);

        chat.setDate_time(new Date());
        chat.setFrom_user_id(logged_user);
        chat.setTo_user_id(other_user);
        chat.setMessage(message);
        
        //save in db
        session.save(chat);
        try {
             session.beginTransaction().commit();
               responesJson.addProperty("success", true);
        } catch (Exception e) {
        }

           response.setContentType("application/json");
        response.getWriter().write(gson.toJson(responesJson));
    }

}
