package com.example.Kouvee.constants;

import com.example.Kouvee.services.Impl.FileServiceImpl;

public class APIConstant {
    public static final String API = "/api";
    public static final String SAMPLE = API + "/sample";
    public static final String AUTH = "/auth";
    public static final String REGISTER = "/register";
    public static final String PAGINATION = "/page";
    public static final String AVAILABLE = "/available";
    public static final String FILE = "/file";
    public static final String FILE_UPLOAD =  "/upload";
    public static final String IMAGE_UPLOAD = FILE_UPLOAD + "/image";

    public static final String AVAILABLE_SERVICE_PRICE__ANIMAL_TYPE = AVAILABLE+"/animal-type/{id}";
    public static final String AVAILABLE_SERVICE_PRICE__ANIMAL_SIZE = AVAILABLE+"/animal-size/{id}/{id_type}";

    public static final String GET_IMAGE_FILE = "/{dir}/{fileName}";


    public static final String BASE_ID = "/{id}";
    public static final String BASE_SEARCH = "/search/{keyword}";

    public static final String ANIMAL_TYPE = API+"/animal-type";

    public static final String ANIMAL_SIZE = API+"/animal-size";

    public static final String ANIMAL = API+"/animal";

    public static final String SUPPLIER = API+"/supplier";

    public static final String PRODUCT = API+"/product";
    public static final String PRODUCT_UPLOAD_IMAGE = IMAGE_UPLOAD + "/product/{id}";

    public static final String SERVICE = API+"/service";

    public static final String SERVICE_PRICE = API+"/service-price";

    public static final String PROCUREMENT = API+"/procurement";

    public static final String USER = API + "/user";
    public static final String ADMIN = API + "/admin";
    public static final String SET_ROLE = "/role/{id}/{to}";
    public static final String MEMBER_PAGINATION = "/page/member";
    public static final String STAFF_PAGINATION = "/page/staff";
}
