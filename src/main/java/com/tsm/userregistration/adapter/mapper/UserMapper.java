package com.tsm.userregistration.adapter.mapper;

import com.tsm.userregistration.domain.model.User;
import com.tsm.userregistration.adapter.web.dto.UserRequest;
import com.tsm.userregistration.adapter.web.dto.UserResponse;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toDomain(UserRequest request) {
        User user = new User();
        user.setUserId(request.getUserId());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setPhone(request.getPhone());
        return user;
    }

    public UserResponse toResponse(User user) {
        UserResponse response = new UserResponse();
        response.setUserId(user.getUserId());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        return response;
    }
}
