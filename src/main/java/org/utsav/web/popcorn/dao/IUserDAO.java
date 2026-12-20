package org.utsav.web.popcorn.dao;

import org.utsav.web.popcorn.entity.User;

public interface IUserDAO {
    User getUser(int id);

    void createUser(User user);

    User validateUser(String userNameOrEmail, String password);

    void deleteUser(int id);

    void updateUser(int id, User user);
}
