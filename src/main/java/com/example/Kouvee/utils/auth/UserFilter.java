package com.example.Kouvee.utils.auth;

import com.example.Kouvee.models.user.User;

public abstract class UserFilter {
    abstract boolean isAuthorized(User user);
    protected boolean filter(User user){
        return isAuthorized(user) && user != null;
    }


    public static class CustomerFilterAdapter extends UserFilter {
        @Override
        boolean isAuthorized(User user) {
            return user.getRole().isCustomer();
        }
    }
    public static class OwnerFilterAdapter extends UserFilter {
        @Override
        boolean isAuthorized(User user) {
            return user.getRole().isOwner();
        }
    }
    public static class CashierFilterAdapter extends UserFilter {
        @Override
        boolean isAuthorized(User user) {
            return user.getRole().isCashier();
        }
    }
    public static class CustomerServiceFilterAdapter extends UserFilter {
        @Override
        boolean isAuthorized(User user) {
            return user.getRole().isCustomerService();
        }
    }
    public static class NullableServiceFilterAdapter extends UserFilter {
        @Override
        boolean isAuthorized(User user) {
            return true;
        }
    }static class UserFilterFactory {
        public UserFilter create(UserFilterType type){
            switch (type){
                case OWNER:{
                    return new OwnerFilterAdapter();
                }
                case CASHIER:{
                    return new CashierFilterAdapter();
                }
                case CUSTOMER:{
                    return new CustomerFilterAdapter();
                }
                case CUSTOMER_SERVICE:{
                    return new CustomerServiceFilterAdapter();
                }
                case NULLABLE:{
                    return new NullableServiceFilterAdapter();
                }
                default:{
                    return null;
                }
            }
        }
    }
}
