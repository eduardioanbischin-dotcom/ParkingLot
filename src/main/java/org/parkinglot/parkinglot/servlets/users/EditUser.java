package org.parkinglot.parkinglot.servlets.users;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.parkinglot.parkinglot.common.UserDto;
import org.parkinglot.parkinglot.ejb.Userbean;

import java.io.IOException;
import java.util.Arrays;

@ServletSecurity(value=@HttpConstraint(rolesAllowed = "WRITE_USERS"))
@WebServlet(name="EditUser",value="/EditUser")
public class EditUser extends HttpServlet {

    @Inject
    Userbean userbean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Long userId = Long.parseLong(request.getParameter("id"));
        UserDto user = userbean.findById(userId);
        request.setAttribute("user", user);
        request.getRequestDispatcher("/WEB-INF/pages/users/editUsers.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        Long userId = Long.parseLong(request.getParameter("user_id"));
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (username == null || username.trim().length() < 3 || username.trim().length() > 100) {
            request.setAttribute("errorMessage", "Username-ul trebuie să aibă între 3 și 100 de caractere.");
            request.setAttribute("user", userbean.findById(userId));
            request.getRequestDispatcher("/WEB-INF/pages/users/editUsers.jsp").forward(request, response);
            return;
        }

        if (email == null || email.trim().length() < 3 || email.trim().length() > 100 || !email.contains("@")) {
            request.setAttribute("errorMessage", "Introdu o adresă de email validă.");
            request.setAttribute("user", userbean.findById(userId));
            request.getRequestDispatcher("/WEB-INF/pages/users/editUsers.jsp").forward(request, response);
            return;
        }

        userbean.updateUser(userId, username.trim(), email.trim(), password);
        response.sendRedirect(request.getContextPath() + "/Users");
    }
}
