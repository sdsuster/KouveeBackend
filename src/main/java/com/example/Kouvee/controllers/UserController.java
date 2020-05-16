package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.blibli.oss.common.response.ResponseHelper;
import com.example.Kouvee.annotations.Customer;
import com.example.Kouvee.annotations.Owner;
import com.example.Kouvee.constants.APIConstant;
import com.example.Kouvee.models.animal_type.AnimalTypeResponse;
import com.example.Kouvee.models.supplier.Supplier;
import com.example.Kouvee.models.supplier.SupplierResponse;
import com.example.Kouvee.models.user.Password;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.models.user.UserRequest;
import com.example.Kouvee.models.user.UserResponse;
import com.example.Kouvee.services.Impl.UserServiceImpl;
import com.example.Kouvee.utils.PageableHelper;
import com.example.Kouvee.utils.PagingHelper;
import io.swagger.annotations.Api;
import org.hibernate.cfg.NotYetImplementedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Api
@RestController
@RequestMapping(APIConstant.USER)
public class UserController implements BaseController<UserRequest, UserResponse> {

    @Autowired
    UserServiceImpl userService;

    @Override
    @GetMapping(APIConstant.BASE_ID)
    public Response<UserResponse> find(@PathVariable Long id,@Customer User user) {

        return ResponseHelper.ok(userService.find(id).toResponse());
    }

    @PutMapping("/password")
    public Response<Boolean> updatePassword(@RequestBody Password password, @Customer User user){
        return ResponseHelper.ok(userService.changePassword(password, user));
    }

    @Override
    @DeleteMapping(APIConstant.BASE_ID)
    public Response<UserResponse> delete(@PathVariable Long id, @Customer User user) {

        return ResponseHelper.ok(userService.delete(id).toResponse());
    }

    @Override
    public Response<UserResponse> store(@RequestBody UserRequest obj, @Customer User user) {
        throw new NotYetImplementedException();
    }

    @Override
    @PutMapping(APIConstant.BASE_ID)
    public Response<UserResponse> update(@PathVariable Long id, @RequestBody UserRequest obj,@Customer User user) {
        return ResponseHelper.ok(userService.update(id, obj).toResponse());
    }

    @PutMapping()
    public Response<UserResponse> updateProfile(@RequestBody UserRequest obj,@Customer User user) {
        return ResponseHelper.ok(userService.update(user, obj).toResponse());
    }

    @Override
    @GetMapping(APIConstant.BASE_SEARCH)
    public Response<List<UserResponse>> searchByKeyword(@PathVariable String keyword, @Customer User user) {
        List<UserResponse> userResponses = new ArrayList<>();
        userService.searchByKeyword(keyword).forEach(user1 -> userResponses.add(user1.toResponse()));

        return ResponseHelper.ok(userResponses);
    }

    @Override
    @GetMapping
    public Response<List<UserResponse>> all(@Customer User user) {
        List<UserResponse> userResponses = new ArrayList<>();
        userService.all().forEach(user1 -> userResponses.add(user1.toResponse()));
        return ResponseHelper.ok(userResponses);
    }

    @GetMapping(APIConstant.STAFF)
    public Response<List<UserResponse>> allStaff(@Customer User user) {

        return allStaff(null, null, 1, 99999, null, user);
    }
    @GetMapping(APIConstant.STAFF_SEARCH)
    public Response<List<UserResponse>> allStaff(@PathVariable  String keyword,@Customer User user) {

        return allStaff(null, null, 1, 99999, keyword, user);
    }
    @GetMapping(APIConstant.MEMBER)
    public Response<List<UserResponse>> allMember(@Customer User user) {

        return allMember(null, null, 1, 99999, null, user);
    }
    @GetMapping(APIConstant.MEMBER_SEARCH)
    public Response<List<UserResponse>> allMember(@PathVariable  String keyword,@Customer User user) {

        return allMember(null, null, 1, 99999, keyword, user);
    }
    @Override
    @GetMapping(APIConstant.PAGINATION)
    public Response<List<UserResponse>> all(@RequestParam(required = false) String sortBy,
                                                @RequestParam(required = false) String orderBy,
                                                @RequestParam(defaultValue = "1") int offset,
                                                @RequestParam(defaultValue = "25") int limit,
                                                @RequestParam(required = false) String keyword,
                                                @Customer User user) {
        Page<User> page = userService.pagination(PageableHelper.of(sortBy, orderBy, offset, limit), keyword);
        List<UserResponse> responseList = new ArrayList<>();
        page.filter(user1 -> user1.getDeletedAt() == null).forEach(o -> responseList.add(o.toResponse()));

        Response<List<UserResponse>> response = ResponseHelper.ok(responseList);
        response.setPaging(PagingHelper.of(limit, page));

        return response;
    }
    @GetMapping(APIConstant.MEMBER_PAGINATION)
    public Response<List<UserResponse>> allMember(@RequestParam(required = false) String sortBy,
                                                  @RequestParam(required = false) String orderBy,
                                                  @RequestParam(defaultValue = "1") int offset,
                                                  @RequestParam(defaultValue = "25") int limit,
                                                  @RequestParam(required = false) String keyword,
                                                  @Customer User user) {
        Page<User> page = userService.allMember(PageableHelper.of(sortBy, orderBy, offset, limit), keyword);
        List<UserResponse> responseList = new ArrayList<>();
        page.filter(user1 -> user1.getRole().getName().equals("Customer")
                            && (keyword==null
                || user1.getName().toLowerCase().contains(keyword.toLowerCase()))).forEach(o -> responseList.add(o.toResponse()));

        Response<List<UserResponse>> response = ResponseHelper.ok(responseList);
        response.setPaging(PagingHelper.of(limit, page));

        return response;
    }
    @GetMapping(APIConstant.STAFF_PAGINATION)
    public Response<List<UserResponse>> allStaff(@RequestParam(required = false) String sortBy,
                                                  @RequestParam(required = false) String orderBy,
                                                  @RequestParam(defaultValue = "1") int offset,
                                                  @RequestParam(defaultValue = "25") int limit,
                                                  @RequestParam(required = false) String keyword,
                                                  @Customer User user) {
        Page<User> page = userService.allStaff(PageableHelper.of(sortBy, orderBy, offset, limit), keyword);
        List<UserResponse> responseList = new ArrayList<>();
        page.filter(user1 -> !user1.getRole().getName().equals("Customer")
                            && !user1.getRole().getName().equals("NonAccount")
                            && (keyword==null
                            || user1.getName().toLowerCase().contains(keyword.toLowerCase()))).forEach(o -> responseList.add(o.toResponse()));

        Response<List<UserResponse>> response = ResponseHelper.ok(responseList);
        response.setPaging(PagingHelper.of(limit, page));

        return response;
    }
    @PatchMapping
    public Response<List<UserResponse>> delete(@RequestBody List<Long> ids, @Customer User user){
        return  ResponseHelper
                .ok(userService.delete(ids)
                        .flatMap(user1 -> Stream.of(user1.toResponse()))
                        .collect(Collectors.toList())
                );
    }

}
