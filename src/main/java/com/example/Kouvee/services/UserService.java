package com.example.Kouvee.services;

import com.example.Kouvee.models.user.User;
import com.example.Kouvee.models.user.UserRequest;
import com.example.Kouvee.models.user.UserResponse;

public interface UserService  extends BaseService<UserRequest, User>{
    User findByUsername(String username);
    UserResponse createUser(UserRequest userRequest);
    UserResponse login(UserRequest user);
}
