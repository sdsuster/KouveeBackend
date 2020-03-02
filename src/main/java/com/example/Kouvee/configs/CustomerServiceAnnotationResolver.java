package com.example.Kouvee.configs;


import com.example.Kouvee.annotations.CustomerService;
import com.example.Kouvee.exceptions.Unauthorized;
import com.example.Kouvee.models.user.User;
import com.example.Kouvee.utils.auth.JwtRequestFilter;
import com.example.Kouvee.utils.auth.UserFilterType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.MethodParameter;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

import javax.servlet.http.HttpServletRequest;

@Slf4j
@Component
public class CustomerServiceAnnotationResolver implements HandlerMethodArgumentResolver {

    @Autowired
    JwtRequestFilter jwtRequestFilter;

    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return User.class.isAssignableFrom(parameter.getParameterType()) && parameter.getParameterAnnotation(CustomerService.class) != null;
    }

    @Override
    public Object resolveArgument(MethodParameter parameter, ModelAndViewContainer mavContainer, NativeWebRequest webRequest, WebDataBinderFactory binderFactory) throws Exception {
        HttpServletRequest request
                = (HttpServletRequest) webRequest.getNativeRequest();

        String token = request.getHeader("Authorization");


        User user = jwtRequestFilter.doFilterInternal(request, UserFilterType.CUSTOMER, token);
        if(user == null){
            throw new Unauthorized("UnAuthorized");
        }
        return user;
    }
}
