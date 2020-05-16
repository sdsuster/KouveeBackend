package com.example.Kouvee.services.Impl;

import com.example.Kouvee.models.product.Product;
import com.example.Kouvee.models.role.Role;
import com.example.Kouvee.models.supplier.Supplier;
import com.example.Kouvee.models.user.Password;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.models.user.UserRequest;
import com.example.Kouvee.models.user.UserResponse;
import com.example.Kouvee.repositories.RoleRepository;
import com.example.Kouvee.repositories.UserRepository;
import com.example.Kouvee.services.UserService;
import com.example.Kouvee.utils.auth.JwtTokenUtil;
import javassist.NotFoundException;
import lombok.SneakyThrows;
import org.hibernate.cfg.NotYetImplementedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;
    @Autowired
    RoleRepository roleRepository;
    @Autowired
    BCryptPasswordEncoder passwordEncoder;
    @Autowired
    JwtTokenUtil jwtTokenUtil;
    @Autowired
    EmailVerificationServiceImpl emailVerificationService;
    @Autowired
    FileServiceImpl fileService;

    @Autowired
    EmailServiceImpl emailService;

    public static final String NOT_FOUND_MSG = "User tidak ditemukan!";

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    @Transactional
    public UserResponse createUser(UserRequest userRequest) {
        User user = User.builder().email(userRequest.getEmail())
                                    .password(passwordEncoder.encode(userRequest.getPassword()))
                                    .role(roleRepository.getOneByNameIs("Customer"))
                                    .username(userRequest.getUsername()).build();
        user.setName(userRequest.getName());
        user.setBirthDate(userRequest.getBirthDate());
        emailService.sendEmailVerification(emailVerificationService.generate(user));
        return userRepository.save(user).toResponse();
    }

    @Override
    public UserResponse login(UserRequest user) {

        User user1 =  userRepository.findByUsernameAndDeletedAtIsNull(user.getUsername());
        if(user1 == null){
            return  null;
        }else{
            if(passwordEncoder.matches(user.getPassword(), user1.getPassword())){
                return user1.toResponse();
            }else return null;
        }
    }

    @Override
    @SneakyThrows
    public User find(Long id) {
        return Optional.ofNullable(userRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException(NOT_FOUND_MSG));
    }

    @Override
    @SneakyThrows
    public User delete(Long id) {
        User user = Optional.ofNullable(userRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException(NOT_FOUND_MSG));
        user.setDeletedAt(new Date());
        return userRepository.save(user);
    }

    @Override
    public User store(UserRequest obj) {
        throw new NotYetImplementedException();
    }

    @Override
    @SneakyThrows
    public User update(Long id, UserRequest obj) {
        User user = Optional.ofNullable(userRepository.findByIdAndDeletedAtIsNull(id)).orElseThrow(() -> new NotFoundException(NOT_FOUND_MSG));

        user.setName(obj.getName());
        user.setBirthDate(obj.getBirthDate());
        user.setTelephone(obj.getTelephone());
        user.setAddress(obj.getAddress());

        return userRepository.save(user);
    }
    @SneakyThrows
    public User update(User u, UserRequest obj) {
        User user = Optional.ofNullable(userRepository.findByIdAndDeletedAtIsNull(u.getId())).orElseThrow(() -> new NotFoundException(NOT_FOUND_MSG));

        user.setName(obj.getName());
        user.setBirthDate(obj.getBirthDate());
        user.setTelephone(obj.getTelephone());
        user.setAddress(obj.getAddress());

        return userRepository.save(user);
    }

    @Override
    public List<User> all() {
        return userRepository.findAll();
    }

    @Override
    public List<User> searchByKeyword(String keyword) {
        List<User> supplierResponses = new ArrayList<>();

        ExampleMatcher nameMatcher = getMatcher(keyword );

        User userExample = User.builder().telephone(keyword)
                .email(keyword)
                .address(keyword)
                .build();
        userExample.setName(keyword);

        Example<User> userExample1 = Example.of(userExample, nameMatcher);

        userRepository.findAll(userExample1).stream().filter(user -> user.getDeletedAt() == null).
                forEach(supplierResponses::add);

        return supplierResponses;
    }

    private ExampleMatcher getMatcher(String role) {
        return ExampleMatcher.matching()
                .withMatcher("name", ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase())
                .withMatcher("deletedAt", ExampleMatcher.GenericPropertyMatchers.exact());
    }

    @Override
    public Page<User> pagination(Pageable pageable, String keyword) {
        if(keyword ==null)
            return userRepository.findByDeletedAtIsNull(pageable);
        else {
            return userRepository.findByNameContainingIgnoreCaseAndDeletedAtIsNull(keyword, pageable);
        }
    }
    public Page<User> paginationAll(Pageable pageable, String keyword) {
        if(keyword ==null)
            return userRepository.findAll(pageable);
        else {
            return userRepository.findByNameContainingIgnoreCaseAndDeletedAtIsNull(keyword, pageable);
        }
    }
    public Page<User> allStaff(Pageable pageable, String keyword) {
        if(keyword ==null)
            return userRepository.findByRoleNameNotAndDeletedAtIsNull("Customer", pageable);
        else {
            return userRepository.findByNameContainingIgnoreCaseAndRoleNameNotAndDeletedAtIsNull(keyword,"Customer", pageable);
        }
    }
    public Page<User> allMember(Pageable pageable, String keyword) {
        if(keyword ==null || keyword == "")
            return userRepository.findByRoleNameAndDeletedAtIsNull("Customer", pageable);
        else {
            return userRepository.findByNameContainingIgnoreCaseAndRoleNameAndDeletedAtIsNull(keyword,"Customer", pageable);
        }
    }

    private Page<User> getUsers(Pageable pageable, String keyword) {
        ExampleMatcher nameMatcher = getMatcher("Customer");
        User userExample = User.builder().telephone(keyword)
                .email(keyword)
                .address(keyword)
                .build();
        userExample.setName(keyword);

        Example<User> userExample1 = Example.of(userExample, nameMatcher);

        return userRepository.findAll(userExample1, pageable);
    }

    @Override
    public Stream<User> delete(List<Long> ids) {
        return userRepository.findByIdInAndDeletedAtIsNull(ids).stream().flatMap(supplier -> {
            supplier.setDeletedAt( new Date());
            userRepository.save(supplier);
            return Stream.of(supplier);
        });
    }

    @Override
    @SneakyThrows
    public User setRole(Long id, String to) {
        User user = userRepository.findById(id).get();
        Role role = roleRepository.getOneByNameIs(to);
        if(role == null) throw new NotFoundException(NOT_FOUND_MSG);
        user.setRole(role);
        return userRepository.save(user);
    }

    @Transactional
    @Override
    public Boolean changePassword(Password password, User user) {
        if (!password.getConfirmPass().equals(password.getNewPass())){
            return  false;
        }
        else if(!passwordEncoder.matches(password.getCurrentPass(),user.getPassword())){
            return false;
        }else {
            user.setPassword(passwordEncoder.encode(password.getConfirmPass()));
            userRepository.save(user);
            return true;

        }
    }

    @Override
    public User uploadImage(MultipartFile file, User user) throws Exception{
        String path = fileService.uploadImage(file, FileServiceImpl.PRODUCT_PICS_FILE_DIR, user.getId().toString());
        user.setPhotoUrl(path+"?ts="+new Date().getTime());
        return userRepository.save(user);
    }

}
