package org.parkinglot.parkinglot.ejb;

import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.parkinglot.parkinglot.common.CarDto;
import org.parkinglot.parkinglot.common.UserDto;
import org.parkinglot.parkinglot.entities.Cars;
import org.parkinglot.parkinglot.entities.User;
import org.parkinglot.parkinglot.servlets.Users;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
@Stateless
public class Userbean {  private static final Logger LOG = Logger.getLogger(Userbean.class.getName());
    @PersistenceContext
    EntityManager entityManager;
    public List<UserDto> getUsers(List<User> users) {
        List<UserDto> UserDtos = new ArrayList<>();
        for (User user : users) {
            UserDto e = new UserDto(user.getId(), user.getUsername(), user.getEmail(), user.getPassword());

            UserDtos.add(e);

        }
        return UserDtos;
    }
    public List<UserDto> findAllUsers(){
        LOG.info("findAllUsers");
        try {
            TypedQuery<User> typedQuery = entityManager.createQuery("SELECT u FROM User u", User.class);
            List<User> users = typedQuery.getResultList();
            return getUsers(users);
        }
        catch (Exception ex) {
            throw new EJBException(ex);
        }

    }
}
