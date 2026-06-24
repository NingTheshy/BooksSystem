package com.zhangruibookssystem.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("USERINFO")
public class UserInfo {

    @TableId
    private String userName;

    private String password;

    private String email;

}