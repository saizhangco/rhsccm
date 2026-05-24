package com.daqiao.ec.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;

/**
 * JPA 实体类：权限表 t_permissions
 * 对应 PostgreSQL 表：public.t_permissions
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "t_permissions", schema = "public") // 指定表名和模式
@IdClass(PermissionsPK.class) // 声明联合主键类
public class Permissions implements Serializable {

    private static final long serialVersionUID = 1L;

    // 联合主键：roleid + functionid
    @Id
    @Column(name = "roleid", nullable = false, length = 255)
    private String roleId;

    @Id
    @Column(name = "functionid", nullable = false, length = 255)
    private String functionId;

    // 权限字段
    @Column(name = "permission", nullable = false, length = 255)
    private String permission;
}
