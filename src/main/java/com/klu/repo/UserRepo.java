package com.klu.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klu.model.User;

import java.util.Optional;


@Repository

public interface UserRepo  extends JpaRepository<User, Integer>{
  
  Optional<User> findByUsername(String username);

}