package com.zhangruibookssystem.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zhangruibookssystem.entity.RolePermission;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface RolePermissionMapper extends BaseMapper<RolePermission> {

    @Select("SELECT p.PERM_CODE FROM ROLE_PERMS rp " +
            "JOIN PERMISSIONS p ON rp.PERM_ID = p.PERM_ID " +
            "WHERE rp.ROLE_ID = #{roleId}")
    List<String> selectPermissionsByRoleId(Integer roleId);
}