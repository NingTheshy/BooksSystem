package com.zhangruibookssystem.service.impl;

import com.zhangruibookssystem.entity.UserInfo;
import com.zhangruibookssystem.entity.UserRole;
import com.zhangruibookssystem.mapper.UserInfoMapper;
import com.zhangruibookssystem.mapper.UserRoleMapper;
import com.zhangruibookssystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserInfoMapper userInfoMapper;

    @Autowired
    private UserRoleMapper userRoleMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public boolean register(String userName, String password, String email) {
        if (isUsernameExist(userName)) {
            return false;
        }

        UserInfo userInfo = new UserInfo();
        userInfo.setUserName(userName);
        userInfo.setPassword(passwordEncoder.encode(password));
        userInfo.setEmail(email);
        userInfoMapper.insert(userInfo);

        UserRole userRole = new UserRole();
        userRole.setUsername(userName);
        userRole.setRoleId(2); // ROLE_ID=2 为普通用户角色(user)
        userRoleMapper.insert(userRole);

        return true;
    }

    @Override
    public boolean isUsernameExist(String userName) {
        return userInfoMapper.selectById(userName) != null;
    }
}