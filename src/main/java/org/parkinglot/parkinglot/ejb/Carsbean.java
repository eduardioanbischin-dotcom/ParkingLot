
package org.parkinglot.parkinglot.ejb;

import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jdk.internal.org.jline.utils.Log;
import org.parkinglot.parkinglot.common.CarDto;
import org.parkinglot.parkinglot.common.CarPhotoDto;
import org.parkinglot.parkinglot.entities.CarPhoto;
import org.parkinglot.parkinglot.entities.Cars;
import org.parkinglot.parkinglot.entities.User;

import java.util.ArrayList;
import java.util.Collection;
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
public CarDto findById(Long id){
    LOG.info("findById");
    try{
        Cars car=entityManager.find(Cars.class, id);
        return new CarDto(car.getId(), car.getLicensePlate(), car.getParkingSpot(), car.getOwner().getUsername());

    }
    catch (Exception ex) {throw new EJBException(ex);}
}
public void updateCar(Long carId,String licensePlate,String parkingSpot,Long userId){
    LOG.info("updateCar");

    Cars car=entityManager.find(Cars.class,carId);
    car.setLicensePlate(licensePlate);
    car.setParkingSpot(parkingSpot);

    //remove this car from the old owner
    User oldUser=car.getOwner();
    oldUser.getCars().remove(car);

    //add the car to its new owner
    User user=entityManager.find(User.class,userId);
    user.getCars().add(car);
    car.setOwner(user);
}
public void createCar(String licensePlate,String parkingSpot,Long userId){
    LOG.info("createCar");
    Cars car=new Cars();
    car.setLicensePlate(licensePlate);
    car.setParkingSpot(parkingSpot);
    User user=entityManager.find(User.class,userId);
user.getCars().add(car);
car.setOwner(user);
entityManager.persist(car);
}
public void deleteCarsByIds(Collection<Long> carIds){
    LOG.info("deleteCarsByIds");
    for(Long carId:carIds){
        Cars car=entityManager.find(Cars.class,carId);
        entityManager.remove(car);
    }
}
    public void addPhotoToCar(Long carId, String filename, String fileType, byte[] fileContent) {
        LOG.info("addPhotoToCar");
        CarPhoto photo = new CarPhoto();
        photo.setFilename(filename);
        photo.setFileType(fileType);
        photo.setFileContent(fileContent);
        Cars car = entityManager.find(Cars.class, carId);
        if (car.getPhoto() != null) {
            entityManager.remove(car.getPhoto());
        }
        car.setPhoto(photo);
        photo.setCar(car);
        entityManager.persist(photo);
    }
    public CarPhotoDto findPhotoByCarId(Integer carId) {
        List<CarPhoto> photos = entityManager
                .createQuery("SELECT p FROM CarPhoto p where p.car.id = :id", CarPhoto.class)
                .setParameter("id", carId)
                .getResultList();
        if (photos.isEmpty()) {
            return null;
        }
        CarPhoto photo = photos.get(0); // the first element
        return new CarPhotoDto(photo.getId(), photo.getFilename(), photo.getFileType(),
                photo.getFileContent());
    }
}
