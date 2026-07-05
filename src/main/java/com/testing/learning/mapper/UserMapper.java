package com.testing.learning.mapper;

import com.testing.learning.users.dto.UserDTO;
import com.testing.learning.users.dto.UserRequestDTO;
import com.testing.learning.users.entity.UserEntity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class UserMapper {
    private UserMapper(){}

    public static UserDTO toDTO(UserEntity user) {
        return new UserDTO(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getCountry(),
                user.getWebsite(),
                user.getUsername(),
                user.getFollowers(),
                user.getFollowing()
        );
    }

    public static List<UserDTO> toDTOList(List<UserEntity> users) {
        List<UserDTO> response = new ArrayList<>();

        for (UserEntity user : users) {
            response.add(toDTO(user));
        }

        return response;
    }

    public static UserEntity toEntity(UserRequestDTO request, String id) {
        UserEntity user = new UserEntity();

        user.setId(id);
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setLastConnection(LocalDateTime.now().toString());
        user.setCountry(request.getCountry());
        user.setWebsite(request.getWebsite());
        user.setUsername(request.getUsername());
        user.setFollowers(request.getFollowers() != null ? request.getFollowers() : 0);
        user.setFollowing(request.getFollowing() != null ? request.getFollowing() : 0);

        return user;
    }

    public static void updateEntityFromRequest(UserEntity user, UserRequestDTO request) {
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setCountry(request.getCountry());
        user.setWebsite(request.getWebsite());
        user.setUsername(request.getUsername());
        user.setFollowers(request.getFollowers() != null ? request.getFollowers() : 0);
        user.setFollowing(request.getFollowing() != null ? request.getFollowing() : 0);
    }
}
