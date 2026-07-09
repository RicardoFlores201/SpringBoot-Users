package com.testing.learning.users.service;

import com.testing.learning.users.dto.UserDTO;
import com.testing.learning.users.dto.UserRequestDTO;

import java.util.List;

//Define qué funciones ofrece el servicio
// para que UserServiceImpl defina el cómo se hacen las funciones
public interface UserService {

    List<UserDTO> findAll();

    List<UserDTO> findAll(String country, Integer followers);

    List<UserDTO> findAllByCountry(String country);

    UserDTO findById(String id);

    UserDTO findByUsername(String username);

    List<UserDTO> findAllByFollowers(Integer followers);

    List<UserDTO> findAllByFollowersAndCountry(Integer followers, String country);

    UserDTO createUser(UserRequestDTO userRequestDTO);

    UserDTO updateUser(UserRequestDTO userRequestDTO, String id);

    void deleteUser(String id);
}
