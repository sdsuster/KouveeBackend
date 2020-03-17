package com.example.Kouvee.controllers;

//import com.blibli.oss.command.exception.CommandValidationException;

import com.blibli.oss.common.error.ErrorWebFluxControllerHandler;
import com.blibli.oss.common.error.Errors;
import com.blibli.oss.common.response.Response;
import com.example.Kouvee.exceptions.InvalidOrderItemException;
import com.example.Kouvee.exceptions.Unauthorized;
import javassist.NotFoundException;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.springframework.context.MessageSource;
import org.springframework.context.MessageSourceAware;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.servlet.http.HttpServletResponse;
import javax.validation.ConstraintViolationException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class ErrorController implements ErrorWebFluxControllerHandler, MessageSourceAware {
    @Getter
    @Setter
    private MessageSource messageSource;
    @Override
    public Logger getLogger() {
        return log;
    }
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(ConstraintViolationException.class)
    public Response<Object> validationException(ConstraintViolationException e){
        getLogger().warn(MethodArgumentNotValidException.class.getName(), e);
        Response<Object> response = new Response<>();
        response.setCode(HttpStatus.BAD_REQUEST.value());
        response.setStatus(HttpStatus.BAD_REQUEST.name());
        response.setErrors(Errors.from(e.getConstraintViolations()));
        return response;
    }

    @ExceptionHandler( DataIntegrityViolationException.class)
    public Response<Object> validationException(DataIntegrityViolationException e, HttpServletResponse servletResponse){
        getLogger().warn(MethodArgumentNotValidException.class.getName(), e);
        Response<Object> response = new Response<>();

        org.hibernate.exception.ConstraintViolationException exDetail =
                (org.hibernate.exception.ConstraintViolationException) e.getCause();

        response.setCode(HttpStatus.CONFLICT.value());
        response.setStatus(HttpStatus.CONFLICT.name());
        servletResponse.setStatus(HttpServletResponse.SC_CONFLICT);
        Map<String, List<String>> map = new HashMap<>();
        List<String> errList = new ArrayList<>();
        errList.add("Data yang dimasukan tidak unik!" );
        map.put("messages", errList);
        response.setErrors(map);
        return response;
    }
    @ExceptionHandler(Unauthorized.class)
    public Response<Object> unAuthorizedException(Unauthorized e, HttpServletResponse servletResponse){
        getLogger().warn(MethodArgumentNotValidException.class.getName(), e);
        Response<Object> response = new Response<>();
        response.setCode(HttpStatus.UNAUTHORIZED.value());
        response.setStatus(HttpStatus.UNAUTHORIZED.name());
        servletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//        response.setErrors("Anda tidak dapat mengakses halaman ini karena belum login atau role tidak sesuai.");
        return response;
    }
    @ExceptionHandler(NotFoundException.class)
    public Response<Object> notFoundException(NotFoundException e, HttpServletResponse servletResponse){
        getLogger().warn(MethodArgumentNotValidException.class.getName(), e);
        Response<Object> response = new Response<>();
        response.setCode(HttpStatus.NOT_FOUND.value());
        response.setStatus(HttpStatus.NOT_FOUND.name());
        Map<String, List<String>> map = new HashMap<>();
        List<String> errList = new ArrayList<>();
        errList.add(e.getMessage());
        map.put("messages", errList);
        response.setErrors(map);
        servletResponse.setStatus(HttpServletResponse.SC_NOT_FOUND);
        return response;
    }
    @ExceptionHandler(InvalidOrderItemException.class)
    public Response<Object> invalidOrderItem(InvalidOrderItemException e, HttpServletResponse servletResponse){
        getLogger().warn(MethodArgumentNotValidException.class.getName(), e);
        Response<Object> response = new Response<>();
        response.setCode(HttpStatus.BAD_REQUEST.value());
        response.setStatus(HttpStatus.BAD_REQUEST.name());
        Map<String, List<String>> map = new HashMap<>();
        List<String> errList = new ArrayList<>();
        errList.add(e.getMessage());
        map.put("messages", errList);
        response.setErrors(map);
        servletResponse.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        return response;
    }
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public Response<Object> unAuthorizedException(HttpRequestMethodNotSupportedException e){
        getLogger().warn(MethodArgumentNotValidException.class.getName(), e);
        Response<Object> response = new Response<>();
        response.setCode(HttpStatus.NOT_FOUND.value());
        response.setStatus(HttpStatus.NOT_FOUND.name());
        Map<String, List<String>> map = new HashMap<>();
        List<String> errList = new ArrayList<>();
        errList.add(e.getMessage());
        map.put("messages", errList);
        response.setErrors(map);
        return response;
    }
}