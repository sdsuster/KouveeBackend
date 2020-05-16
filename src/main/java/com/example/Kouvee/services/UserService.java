package com.example.Kouvee.services;

import com.example.Kouvee.models.product.Product;
import com.example.Kouvee.models.supplier.Supplier;
import com.example.Kouvee.models.user.Password;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.models.user.UserRequest;
import com.example.Kouvee.models.user.UserResponse;
import com.example.Kouvee.services.Impl.FileServiceImpl;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;
import java.util.stream.Stream;

public interface UserService  extends BaseService<UserRequest, User>{
    User findByUsername(String username);
    UserResponse createUser(UserRequest userRequest);
    UserResponse login(UserRequest user);
    Stream<User> delete(List<Long> ids);
    User setRole(Long id, String to);
    Boolean changePassword(Password password, User user);
    User uploadImage(MultipartFile file, User user) throws Exception;

}
