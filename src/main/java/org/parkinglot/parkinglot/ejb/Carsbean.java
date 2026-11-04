
package org.parkinglot.parkinglot.ejb;

import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.parkinglot.parkinglot.common.CarDto;
import org.parkinglot.parkinglot.entities.Cars;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@Stateless
public class Carsbean {
    private static final Logger LOG = Logger.getLogger(Carsbean.class.getName());
@PersistenceContext
EntityManager entityManager;
public  List<CarDto> getCars(List<Cars> cars) {
    List<CarDto> carDtos = new ArrayList<>();
    for (Cars car : cars) {
        CarDto e = new CarDto(car.getId(), car.getLicensePlate(), car.getParkingSpot(), car.getOwner().getUsername());

        carDtos.add(e);

    }
    return carDtos;
}
public List<CarDto> findAllCars(){
    LOG.info("findAllCars");
    try {
        TypedQuery<Cars> typedQuery = entityManager.createQuery("SELECT c FROM Cars c", Cars.class);
        List<Cars> cars = typedQuery.getResultList();
        return getCars(cars);
    }
    catch (Exception ex) {
        throw new EJBException(ex);
    }

}
}
