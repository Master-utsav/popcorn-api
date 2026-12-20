package org.utsav.web.popcorn.service;

import org.utsav.web.popcorn.dto.UserDTO;
import org.utsav.web.popcorn.dto.UserLoginDTO;

public interface IUserService {
    void createUser(UserDTO userDTO);

    UserDTO validateUser(UserLoginDTO userLoginDTO);

    void deleteUser(int id);

    void updateUser(int id, UserDTO userDTO);

    UserDTO getUser(int id);
}
