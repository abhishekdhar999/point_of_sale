
package com.increff.training.dto;

import com.increff.training.api.UserApi;
import com.increff.training.model.form.UserForm;
import com.increff.training.pojo.UserPojo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class UserDto {
    @Autowired
    private UserApi userApi;

    private final BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
    public void registerUser(UserForm userForm){
        UserPojo userPojo = new UserPojo();
        userPojo.setEmail(userForm.getEmail().toLowerCase());
        userPojo.setPassword(bCryptPasswordEncoder.encode(userForm.getPassword()));
        userApi.add(userPojo);
    }
}
