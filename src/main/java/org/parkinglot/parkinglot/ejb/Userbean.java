package org.parkinglot.parkinglot.ejb;

import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.parkinglot.parkinglot.common.UserDto;
import org.parkinglot.parkinglot.entities.User;
import org.parkinglot.parkinglot.entities.Usergroup;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;
@Stateless
public class Userbean {
    private static final Logger LOG = Logger.getLogger(Userbean.class.getName());

    @Inject
    Passwordbean passwordbean;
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

    public List<UserDto> findAllUsers() {
        LOG.info("findAllUsers");
        try {
            TypedQuery<User> typedQuery = entityManager.createQuery("SELECT u FROM User u", User.class);
            List<User> users = typedQuery.getResultList();
            return getUsers(users);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }

    }

    public void createUser(String username, String email, String password, Collection<String> groups) {
        LOG.info("createUser");
        User newUser = new User();
        newUser.setUsername(username);
        newUser.setEmail(email);
        newUser.setPassword(passwordbean.convertToSha256(password));
        entityManager.persist(newUser);
        assignGroupsToUser(username, groups);
    }

    private void assignGroupsToUser(String username, Collection<String> groups) {
        LOG.info("assignGroupsToUser");
        for (String group : groups) {
            Usergroup userGroup = new Usergroup();
            userGroup.setUsername(username);
            userGroup.setUserGroup(group);
            entityManager.persist(userGroup);
        }
    }
    public Collection<String> findUsernamesByUserIds(Collection<Long> userIds){
    List<String> usernames=entityManager.createQuery("SELECT u.username FROM User u WHERE u.id IN :userIds",String.class).setParameter("userIds",userIds).getResultList();
    return usernames;
    }
    public UserDto findById(Long userId) {
        User user = entityManager.find(User.class, userId);
        if (user == null) {
            return null;
        }
        return new UserDto(user.getId(), user.getUsername(), user.getEmail(),user.getPassword());
    }

    public void updateUser(Long userId, String username, String email, String password) {
        LOG.info("updateUser");
        User user = entityManager.find(User.class, userId);
        user.setUsername(username);
        user.setEmail(email);

        if (password != null && !password.trim().isEmpty()) {
            user.setPassword(passwordbean.convertToSha256(password));
        }
    }
}
