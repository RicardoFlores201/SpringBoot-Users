package com.testing.learning.users.service.impl;

import com.testing.learning.mapper.UserMapper;
import com.testing.learning.users.dto.UserDTO;
import com.testing.learning.users.entity.UserEntity;
import com.testing.learning.users.repository.UserRepository;
import com.testing.learning.users.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<UserDTO> findAll(String country, Integer followers) {
        boolean hasCountry = country != null && !country.isBlank();
        boolean hasFollowers = followers != null;

        if (hasCountry && hasFollowers) {
            return findAllByFollowersAndCountry(followers, country);
        }
        if (hasCountry) {
            return findAllByCountry(country);
        }
        if (hasFollowers) {
            return findAllByFollowers(followers);
        }
        return findAll();
    }

    @Override
    public List<UserDTO> findAll(){
        List<UserEntity> users = userRepository.findAll();
        return UserMapper.toDTOList(users);
    }

    @Override
    public UserDTO findById(String id){
        Optional<UserEntity> userEntityOptional = userRepository.findById(id);
        UserDTO userDTO = new UserDTO();

        if (userEntityOptional.isPresent()){
            UserEntity userEntity = userEntityOptional.get();
            return UserMapper.toDTO(userEntity);
        }
        return null;
    }

    @Override
    public UserDTO findByUsername(String username){
        Optional<UserEntity> userEntityOptional = userRepository.findByUsername(username);

        if (userEntityOptional.isPresent()){
            UserEntity userEntity = userEntityOptional.get();
            return UserMapper.toDTO(userEntity);
        }
        return null;
    }

    @Override
    public List<UserDTO> findAllByCountry(String country){
        List<UserEntity> users = userRepository.findAllByCountryIgnoreCase(country);
        return UserMapper.toDTOList(users);
    }

    @Override
    public List<UserDTO> findAllByFollowers(Integer followers){
        List<UserEntity> users = userRepository.findByFollowersGreaterThanEqual(followers);
        return UserMapper.toDTOList(users);
    }

    @Override
    public List<UserDTO> findAllByFollowersAndCountry(Integer followers, String country){
        List<UserEntity> users = userRepository.findByCountryIgnoreCaseAndFollowersGreaterThanEqual(country, followers);
        return UserMapper.toDTOList(users);
    }
}
