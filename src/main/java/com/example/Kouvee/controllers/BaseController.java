package com.example.Kouvee.controllers;

import com.blibli.oss.common.response.Response;
import com.example.Kouvee.models.user.User;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public abstract interface BaseController<T, R> {
    Response<R> find(Long id, User user);
    Response<R> delete(Long id, User user);
    Response<R> store(T obj, User user);
    Response<R> update(Long id, T obj, User user);
    Response<List<R>> searchByKeyword(String keyword, User user);
    Response<List<R>> all(User user);
    Response<List<R>> all(String sortBy, String orderBy, int offset, int limit, String keyword, User user);
}
