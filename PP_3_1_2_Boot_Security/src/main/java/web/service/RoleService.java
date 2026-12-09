package web.service;

import web.model.Role;
import web.model.User;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface RoleService {

    Role createRole(String name);

    Optional<Role> findByName(String name);

    List<Role> findAllById(Set<Long> ids);

    List<Role> findAll();

}
