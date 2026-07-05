package com.testing.learning.users.repository;

import com.testing.learning.users.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

//El String en JpaRepository<UserEntity, String> es el tipo de dato del @Id
public interface UserRepository extends JpaRepository<UserEntity, String> {

    List<UserEntity> findAllByCountryIgnoreCase(String country);
    Optional<UserEntity> findByUsername(String username);
    List<UserEntity> findByFollowersGreaterThanEqual(Integer followers);
    List<UserEntity> findByCountryIgnoreCaseAndFollowersGreaterThanEqual(String country, Integer followers);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);

}
