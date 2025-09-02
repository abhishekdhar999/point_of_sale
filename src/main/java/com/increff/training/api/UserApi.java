package com.increff.training.api;

import com.increff.training.dao.UserDao;
import com.increff.training.pojo.UserPojo;
import com.increff.training.utils.ApiException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(rollbackFor = ApiException.class)
public class UserApi {
    @Autowired
    private UserDao userDao;

    public UserPojo getByEmail(String email) {
        return userDao.getByEmail(email);
    }

    public void add(UserPojo userPojo) {
        userDao.add(userPojo);
    }
}