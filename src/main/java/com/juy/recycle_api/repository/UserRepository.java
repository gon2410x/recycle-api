package com.juy.recycle_api.repository;

import com.juy.recycle_api.domain.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.Optional;

@RepositoryRestResource(exported = false)
public interface UserRepository extends CrudRepository<User, Long> {
    Optional<User> findByUser(String user);
    Optional<User> findByEmail(String email);

}
