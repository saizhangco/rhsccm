package com.daqiao.ec.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 角色表 JPA 实体类
 * 对应数据库表：public.t_userroles
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "t_userroles", schema = "public")
public class UserRoles implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 角色ID (主键)
     * 对应字段：roleid, varchar(18), NOT NULL
     */
    @Id
    @Column(name = "roleid", nullable = false, length = 18)
    private String roleid;

    /**
     * 角色名称
     * 对应字段：rolename, varchar(64), NOT NULL
     */
    @Column(name = "rolename", nullable = false, length = 64)
    private String rolename;

    /**
     * 描述
     * 对应字段：description, varchar(64), NOT NULL
     */
    @Column(name = "description", nullable = false, length = 64)
    private String description;

    /**
     * 创建时间
     * 对应字段：createddate, timestamp(无时区)
     */
    @Column(name = "createddate")
    private LocalDateTime createddate;

    /**
     * 创建人ID
     * 对应字段：createduserid, varchar(18)
     */
    @Column(name = "createduserid", length = 18)
    private String createduserid;

    /**
     * 修改时间
     * 对应字段：modifieddate, timestamp(无时区)
     */
    @Column(name = "modifieddate")
    private LocalDateTime modifieddate;

    /**
     * 修改人ID
     * 对应字段：modifieduserid, varchar(18)
     */
    @Column(name = "modifieduserid", length = 18)
    private String modifieduserid;

    /**
     * 租户ID
     * 对应字段：tenantid, varchar(64)
     */
    @Column(name = "tenantid", length = 64)
    private String tenantid;
}
