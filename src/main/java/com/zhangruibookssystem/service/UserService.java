package com.zhangruibookssystem.service;

import com.zhangruibookssystem.entity.UserInfo;

public interface UserService {

    /**
     * 用户注册（新用户默认角色为 ROLE_USER）
     * @param userName 用户名
     * @param password 密码
     * @param email    邮箱
     * @return true 注册成功，false 注册失败（用户名已存在）
     */
    boolean register(String userName, String password, String email);

    /**
     * 检查用户名是否已存在（用于 Ajax 即时验证）
     * @param userName 用户名
     * @return true 存在，false 不存在
     */
    boolean isUsernameExist(String userName);
}