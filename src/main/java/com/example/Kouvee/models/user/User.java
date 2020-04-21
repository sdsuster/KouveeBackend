package com.example.Kouvee.models.user;

import com.example.Kouvee.models.animalia.Animalia;
import com.example.Kouvee.models.cart.ProductCart;
import com.example.Kouvee.models.cart.ServiceCart;
import com.example.Kouvee.models.role.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import javax.persistence.*;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.Collection;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class User extends Animalia<UserResponse> implements UserDetails {

    @NotNull
    @Column(name = UserConstant.USERNAME, unique = true, updatable = false)
    private String username;

    @Builder.Default()
    @Column(name = UserConstant.AVATAR_URL)
    private String photoUrl = "/file/user-images/default";

    @OneToOne( targetEntity = ProductCart.class, cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default()
    @NotNull
    private ProductCart productCart = new ProductCart();

    @OneToOne( targetEntity = ServiceCart.class, cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default()
    @NotNull
    private ServiceCart serviceCart = new ServiceCart();

    @NotNull
    @Column(name = UserConstant.PASSWORD)
    private String password;

    @NotNull
    @Column(name = UserConstant.EMAIL, unique = true, nullable = false, updatable = false)
    @Email
    private String email;

    @Column(name = UserConstant.TELP)
    private String telephone;

    @Column(name = UserConstant.ADDRESS)
    private String address;

    @ManyToOne(fetch = FetchType.LAZY)
    private Role role;

    @Column(name = UserConstant.IS_VERIFIED)
    @Builder.Default
    private boolean verified = false;

    @Override
    public UserResponse toResponse() {
        UserResponse userResponse = UserResponse.builder().build();
        BeanUtils.copyProperties(this, userResponse);
        userResponse.setRole(getRole().toResponse());
        return userResponse;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return new ArrayList<>();
    }

    @Override
    public boolean isAccountNonExpired() {
        return getDeletedAt() != null;
    }

    @Override
    public boolean isAccountNonLocked() {
        return getDeletedAt() != null;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return false;
    }

    @Override
    public boolean isEnabled() {
        return getDeletedAt() != null;
    }
}
