package com.example.Kouvee.configs;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Autowired
    CustomerAnnotationResolver annotationResolver;
    @Autowired
    CashierAnnotationResolver cashierAnnotationResolver;
    @Autowired
    CustomerServiceAnnotationResolver customerServiceAnnotationResolver;
    @Autowired
    OwnerAnnotationResolver ownerAnnotationResolver;
    @Autowired
    NullableAnnotationResolver nullableAnnotationResolver;
    @Override
    public void addArgumentResolvers(List<HandlerMethodArgumentResolver> resolvers) {
        resolvers.add(nullableAnnotationResolver);
        resolvers.add(annotationResolver);
        resolvers.add(cashierAnnotationResolver);
        resolvers.add(customerServiceAnnotationResolver);
        resolvers.add(ownerAnnotationResolver);
    }
}
