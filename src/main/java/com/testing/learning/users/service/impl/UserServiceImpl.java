package com.testing.learning.users.service.impl;

import com.testing.learning.exception.BadRequestException;
import com.testing.learning.exception.DuplicateResourceException;
import com.testing.learning.exception.ResourceNotFoundException;
import com.testing.learning.mapper.UserMapper;
import com.testing.learning.users.dto.UserDTO;
import com.testing.learning.users.dto.UserRequestDTO;
import com.testing.learning.users.entity.UserEntity;
import com.testing.learning.users.repository.UserRepository;
import com.testing.learning.users.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<UserDTO> findAll(String country, Integer followers) {
        boolean hasCountry = country != null && !country.isBlank();
        boolean hasFollowers = followers != null;

        if (hasFollowers && followers < 0) {
            throw new BadRequestException("El parámetro followers no puede ser negativo");
        }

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
        return UserMapper.toDTOList(userRepository.findAll());
    }

    @Override
    public UserDTO findById(String id){
        UserEntity userEntity = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No existe un usuario con el id: " + id
                ));

        return UserMapper.toDTO(userEntity);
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
        return UserMapper.toDTOList(userRepository.findAllByCountryIgnoreCase(country));
    }

    @Override
    public List<UserDTO> findAllByFollowers(Integer followers){
        return UserMapper.toDTOList(userRepository.findByFollowersGreaterThanEqual(followers));
    }

    @Override
    public List<UserDTO> findAllByFollowersAndCountry(Integer followers, String country){
        return UserMapper.toDTOList(userRepository.findByCountryIgnoreCaseAndFollowersGreaterThanEqual(country, followers));
    }

    @Override
    public UserDTO createUser(UserRequestDTO userRequestDTO) {
        if (userRequestDTO == null) {
            throw new BadRequestException("El cuerpo de la petición no puede ser null");
        }
        String email = userRequestDTO.getEmail();
        String username = userRequestDTO.getUsername();

        if (userRepository.existsByEmail(email)) {
            throw new DuplicateResourceException("Ya existe un usuario con el email: " + email);
        }

        if (userRepository.existsByUsername(username)) {
            throw new DuplicateResourceException("Ya existe un usuario con el username: " + username);
        }

        String id = UUID.randomUUID().toString();
        UserEntity userEntity = UserMapper.toEntity(userRequestDTO, id);
        UserEntity userSaved = userRepository.save(userEntity);
        return UserMapper.toDTO(userSaved);
    }

    @Override
    public UserDTO updateUser(UserRequestDTO userRequestDTO, String id){
        if (id == null || id.isBlank()) {
            throw new BadRequestException("El id es obligatorio");
        }
        if (userRequestDTO == null) {
            throw new BadRequestException("El cuerpo de la petición no puede ser null");
        }

        UserEntity existingUser = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("El usuario con id " + id + " no existe"));

        UserMapper.updateEntityFromRequest(existingUser, userRequestDTO);
        UserEntity userSaved = userRepository.save(existingUser);
        return UserMapper.toDTO(userSaved);
    }

    @Override
    public void deleteUser(String id) {
        if (id == null || id.isBlank()) {
            throw new BadRequestException("El id es obligatorio");
        }

        UserEntity userEntity = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("El usuario con id " + id + " no existe"));

        userRepository.delete(userEntity);
    }
}
