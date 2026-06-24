package com.zhangruibookssystem.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zhangruibookssystem.entity.UserRole;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserRoleMapper extends BaseMapper<UserRole> {

    @Select("SELECT r.ROLE_NAME FROM USER_ROLES ur " +
            "JOIN ROLES r ON ur.ROLE_ID = r.ROLE_ID " +
            "WHERE ur.USERNAME = #{username}")
    List<String> selectRolesByUsername(String username);
}