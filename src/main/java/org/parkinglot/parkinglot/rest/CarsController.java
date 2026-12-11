package org.parkinglot.parkinglot.rest;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.parkinglot.parkinglot.common.CarDto;
import org.parkinglot.parkinglot.ejb.Carsbean;

import java.util.List;

@Path("/cars")
@RolesAllowed("READ_CARS")
public class CarsController {
    @Inject
    Carsbean carsBean;
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<CarDto> findAllCars() {
        return carsBean.findAllCars();
    }
    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public CarDto findCar(@PathParam("id") Long id) {
        return carsBean.findById(id);
    }
}
