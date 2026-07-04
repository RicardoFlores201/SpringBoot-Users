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
        return toDTOList(users);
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
        return toDTOList(users);
    }

    @Override
    public List<UserDTO> findAllByFollowers(Integer followers){
        List<UserEntity> users = userRepository.findByFollowersGreaterThanEqual(followers);
        return toDTOList(users);
    }

    @Override
    public List<UserDTO> findAllByFollowersAndCountry(Integer followers, String country){
        List<UserEntity> users = userRepository.findByCountryIgnoreCaseAndFollowersGreaterThanEqual(country, followers);
        return toDTOList(users);
    }

    private List<UserDTO> toDTOList(List<UserEntity> users) {
        List<UserDTO> response = new ArrayList<>();

        for (UserEntity user : users) {
            response.add(toDTO(user));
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
