package com.example.Kouvee.constants;

import com.example.Kouvee.services.Impl.FileServiceImpl;

public class APIConstant {
    public static final String API = "/api";
    public static final String SAMPLE = API + "/sample";
    public static final String AUTH = "/auth";
    public static final String REGISTER = "/register";
    public static final String MINIMUM = "/minimum";
    public static final String PAGINATION = "/page";
    public static final String AVAILABLE = "/available";
    public static final String FILE = "/file";
    public static final String FILE_UPLOAD =  "/upload";
    public static final String IMAGE_UPLOAD = FILE_UPLOAD + "/image";

    public static final String AVAILABLE_SERVICE_PRICE__ANIMAL_TYPE = AVAILABLE+"/animal-type/{id}";
    public static final String AVAILABLE_SERVICE_PRICE__ANIMAL_SIZE = AVAILABLE+"/animal-size/{id}/{id_type}";

    public static final String GET_IMAGE_FILE = "/{dir}/{fileName}";


    public static final String BASE_ID = "/{id}";
    public static final String DETAIL = "detail/{id}";
    public static final String BASE_SEARCH = "/search/{keyword}";
    public static final String BASE_ALL_DELETE = "/all/{id}";
    public static final String BASE_CONFIRM = "/confirm/{id}";
    public static final String BASE_SET_DONE = "/done/{id}";
    public static final String BASE_USER = "/user";

    public static final String PAYMENT= "/payment"+BASE_ID;

    public static final String ANIMAL_TYPE = API+"/animal-type";

    public static final String ANIMAL_SIZE = API+"/animal-size";

    public static final String ANIMAL = API+"/animal";
    public static final String USER_ANIMAL = API+"/user/animal";
    public static final String EMAIL = API+"/email";

    public static final String REPORT = API+"/report";
    public static final String REPORT_PROCUREMENT = "procurement/detail/{id}";
    public static final String REPORT_TRANSACTION_MONTHLY = "transaction/monthly";
    public static final String REPORT_PROCUREMENT_YEARLY = "procurement/yearly";
    public static final String REPORT_PROCUREMENT_MONTHLY = "procurement/monthly";
    public static final String REPORT_PRODUCT_POPULAR_YEARLY = "transaction/product/popular";
    public static final String REPORT_SERVICE_POPULAR_YEARLY = "transaction/service/popular";
    public static final String REPORT_TRANSACTION_YEARLY = "transaction/yearly";

    public static final String SUPPLIER = API+"/supplier";

    public static final String CART = API+"/cart";
    public static final String PRODUCT_CART = CART+"/product";
    public static final String CART_TO_TRANSACTION = "/to-transaction";
    public static final String CART_ANIMAL = "/animal";
    public static final String CART_CUSTOMER = "/customer";
    public static final String CART_NON_MEMBER = "/non-member";
    public static final String SERVICE_CART = CART+"/service";

    public static final String PRODUCT = API+"/product";
    public static final String PRODUCT_SUPPLIER =  "/supplier/page";
    public static final String PRODUCT_UPLOAD_IMAGE = IMAGE_UPLOAD + "/product/{id}";
    public static final String USER_UPLOAD_IMAGE = IMAGE_UPLOAD + "/user";

    public static final String SERVICE = API+"/service";

    public static final String SERVICE_PRICE = API+"/service-price";
    public static final String SERVICE_PRICE_ANIMAL_PAGE = "/animal/{id}"+PAGINATION;
    public static final String SERVICE_PRICE_ANIMAL = "/animal/{id}";

    public static final String PROCUREMENT = API+"/procurement";
    public static final String DETAIL_PROCUREMENT = API+"/detail-procurement";

    public static final String TRANSACTION_PRODUCT = API+"/transaction/product";
    public static final String TRANSACTION_SERVICE = API+"/transaction/service";

    public static final String USER = API + "/user";
    public static final String ADMIN = API + "/admin";
    public static final String SET_ROLE = "/role/{id}/{to}";
    public static final String MEMBER_PAGINATION = "/page/member";
    public static final String MEMBER_SEARCH = "/member/{keyword}";
    public static final String MEMBER = "/member";
    public static final String STAFF_PAGINATION = "/page/staff";
    public static final String STAFF = "/staff";
    public static final String STAFF_SEARCH = "/staff/{keyword}";
}
