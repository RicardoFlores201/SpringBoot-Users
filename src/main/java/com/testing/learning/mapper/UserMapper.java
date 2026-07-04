package com.testing.learning.mapper;

import com.testing.learning.users.dto.UserDTO;
import com.testing.learning.users.entity.UserEntity;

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
}
