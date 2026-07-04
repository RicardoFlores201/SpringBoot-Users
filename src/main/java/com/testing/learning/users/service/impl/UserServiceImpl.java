package com.testing.learning.users.service.impl;

import com.testing.learning.users.dto.UserDTO;
import com.testing.learning.users.entity.UserEntity;
import com.testing.learning.users.repository.UserRepository;
import com.testing.learning.users.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<UserDTO> findAll(){

        List<UserEntity> users = userRepository.findAll();
        List<UserDTO> response = new ArrayList<>();

        for (UserEntity u : users ){
            UserDTO dto = toDTO(u);
            response.add(dto);
        }
        return response;
    }

    @Override
    public UserDTO findById(String id){

        Optional<UserEntity> userEntityOptional = userRepository.findById(id);
        UserDTO userDTO = new UserDTO();

        if (userEntityOptional.isPresent()){
            UserEntity userEntity = userEntityOptional.get();
            return toDTO(userEntity);
        }
        return null;
    }

    @Override
    public UserDTO findByUsername(String username){

        Optional<UserEntity> userEntityOptional = userRepository.findByUsername(username);

        if (userEntityOptional.isPresent()){
            UserEntity userEntity = userEntityOptional.get();
            return toDTO(userEntity);
        }
        return null;
    }

    @Override
    public List<UserDTO> findAllByCountry(String country){

        List<UserEntity> users = userRepository.findAllByCountryIgnoreCase(country);
        List<UserDTO> response = new ArrayList<>();

        for (UserEntity u : users) {
            response.add(toDTO(u));
        }
        return response;
    }

    private UserDTO toDTO(UserEntity u) {
        return new UserDTO(
                u.getId(),
                u.getFirstName(),
                u.getLastName(),
                u.getEmail(),
                u.getCountry(),
                u.getWebsite(),
                u.getUsername(),
                u.getFollowers(),
                u.getFollowing()
        );
    }

}
