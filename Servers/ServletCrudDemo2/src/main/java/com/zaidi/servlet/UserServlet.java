package com.zaidi.servlet;

import java.io.IOException;
import java.util.List;

import com.zaidi.model.User;
import com.zaidi.service.UserService;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/users")
public class UserServlet extends HttpServlet{

    private UserService userService = new UserService();

    @Override
    public void doPost(HttpServletRequest req,
                        HttpServletResponse res) throws IOException {

        Integer id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String mobile = req.getParameter("mobile");

        if (id == null || email == null || name == null || mobile == null) {
            //return 400
            res.setStatus(400);
            res.setContentType("application/json");
            res.getWriter().write("{\"message\":\"Some fields are missing\"}");
        }

        User user = new User(id, name, email, mobile);
        User createdUser = userService.createUser(user);

        //return json user 201
        res.setStatus(201);
        res.setContentType("application/json");
        res.getWriter().write("{\"message\":\"User added sucessfully\"}");

    }

    @Override
    public void doGet(HttpServletRequest req,
                        HttpServletResponse res) throws IOException {

        String idParam = req.getParameter("id");

        if (idParam == null) {
            //get all users
            List<User> users = userService.getAllUsers();

            //return users
            res.setStatus(200);
        res.setContentType("application/json");
        res.getWriter().write(usersToJson(users));

        }

        Integer id = Integer.parseInt(idParam);

        User userRes = userService.getUserById(id);

        if (userRes == null) {
            //return 404
            res.setStatus(404);
            res.setContentType("application/json");
        }

        //return user 200
        res.setStatus(200);
        res.setContentType("application/json");
        res.getWriter().write(userToJson(userRes));
    }

    @Override
    public void doPut(HttpServletRequest httpServletRequest,
                        HttpServletResponse httpServletResponse) {

    }

    @Override
    public void doDelete(HttpServletRequest httpServletRequest,
                        HttpServletResponse httpServletResponse) {
        
    }

    public String userToJson(User userRes) {
        return "{\"id\":" + userRes.getId()
                + ",\"name\":\"" + userRes.getName()
                + "\",\"email\":\"" + userRes.getEmail()
                + "\",\"mobile\":\"" + userRes.getMobile() + "\"}";
    }

    private String usersToJson(List<User> users) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");

        for (int i = 0; i < users.size(); i++) {
            sb.append(userToJson(users.get(i)));

            if (i < users.size() - 1) {
                sb.append(",");
            }
        }

        sb.append("]");

        return sb.toString();
    }
}
