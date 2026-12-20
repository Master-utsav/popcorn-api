package org.utsav.web.popcorn.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.utsav.web.popcorn.entity.User;

import java.util.Optional;

@Repository
public interface IUserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByUserNameOrEmail(String userName, String email);

    User findByEmail(String email);

    User findByUserName(String userName);
}
