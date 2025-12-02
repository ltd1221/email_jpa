package com.emailjpa.controllers;

import com.emailjpa.data.UserDB;
import com.emailjpa.models.User;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/email")
public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            action = "add";
        }

        if (action.equals("add")) {
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");

            User user = new User();
            user.setFirstName(firstName);
            user.setLastName(lastName);
            user.setEmail(email);

            UserDB.insert(user);

            request.setAttribute("message", "User added successfully.");
        }

        List<User> users = UserDB.getAll();
        request.setAttribute("users", users);

        getServletContext()
                .getRequestDispatcher("/thanks.jsp")
                .forward(request, response);
    }
}
