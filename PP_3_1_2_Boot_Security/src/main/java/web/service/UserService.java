package web.service;

import org.springframework.transaction.annotation.Transactional;
import web.model.Role;
import web.model.User;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface UserService {

    void removeUserById(long id);


    void saveUser(String name, String middleName, String surName,
                  String mail, String rawPassword, Set<Role> roles);


    User getUserById(long id);

    List<User> getAllUsers();


    void updateUser(Long id, String name, String middleName,
                    String surName, String mail, String rawPassword,
                    Set<Role> roles);

    Optional<User> findByMail(String mail);
}
