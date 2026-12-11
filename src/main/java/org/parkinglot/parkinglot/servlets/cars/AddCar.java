package org.parkinglot.parkinglot.servlets.cars;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.parkinglot.parkinglot.common.UserDto;
import org.parkinglot.parkinglot.ejb.Carsbean;
import org.parkinglot.parkinglot.ejb.Userbean;

import java.io.IOException;
import java.util.List;
@ServletSecurity(value = @HttpConstraint(rolesAllowed = {"WRITE_CARS"}))
@WebServlet(name="AddCar", value="/AddCar")
public class AddCar extends HttpServlet {
    @Inject
    Userbean userbean;
    @Inject
Carsbean carsbean;
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
      List<UserDto> users=userbean.findAllUsers();
      request.setAttribute("users",users);
        request.getRequestDispatcher("/WEB-INF/pages/cars/addCar.jsp").forward(request, response);


    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws
            ServletException, IOException {String licensePlate=request.getParameter("license_plate");
        String parkingSpot=request.getParameter("parking_spot");
        Long userId=Long.parseLong(request.getParameter("owner_id"));
        if (licensePlate == null || licensePlate.trim().length() < 3 || licensePlate.trim().length() > 100) {
            request.setAttribute("errorMessage", "Numărul de înmatriculare trebuie să aibă între 3 și 100 de caractere.");
            request.setAttribute("users", userbean.findAllUsers());
            request.getRequestDispatcher("/WEB-INF/pages/cars/addCar.jsp").forward(request, response);
            return;
        }

        if (parkingSpot == null || parkingSpot.trim().length() < 3 || parkingSpot.trim().length() > 100) {
            request.setAttribute("errorMessage", "Locul de parcare trebuie să aibă între 3 și 100 de caractere.");
            request.setAttribute("users", userbean.findAllUsers());
            request.getRequestDispatcher("/WEB-INF/pages/cars/addCar.jsp").forward(request, response);
            return;
        }
        carsbean.createCar(licensePlate,parkingSpot,userId);
        response.sendRedirect(request.getContextPath()+"/Cars");
    }
}
