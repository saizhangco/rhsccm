package com.daqiao.ec.entity;

import lombok.Data;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;
import java.math.BigDecimal;

/**
 * 盒子表实体类
 * 对应数据库表：public.t_box
 */
@Data
@Entity
@Table(name = "t_box", schema = "public") // 指定 PostgreSQL 的 public schema
@DynamicInsert // 插入时仅插入非空字段
@DynamicUpdate // 更新时仅更新修改过的字段
public class Box {

    /**
     * 盒子ID - 主键
     */
    @Id
    @Column(name = "boxid", length = 18, nullable = false)
    private String boxId;

    /**
     * 终端ID
     */
    @Column(name = "terminalid", length = 18, nullable = false)
    private String terminalId;

    /**
     * 端点ID
     */
    @Column(name = "endpointid", length = 18)
    private String endpointId;

    /**
     * 灯ID
     */
    @Column(name = "lampid")
    private Integer lampId;

    /**
     * 容器ID
     */
    @Column(name = "containerid", length = 18)
    private String containerId;

    /**
     * 药品ID
     */
    @Column(name = "medicineid", length = 18, nullable = false)
    private String medicineId;

    /**
     * X坐标
     */
    @Column(name = "pointx")
    private Integer pointX;

    /**
     * Y坐标
     */
    @Column(name = "pointy")
    private Integer pointY;

    /**
     * 宽度
     */
    @Column(name = "width")
    private Integer width;

    /**
     * 高度
     */
    @Column(name = "height")
    private Integer height;

    /**
     * 当前数量（默认0）
     */
    @Column(name = "quantity", precision = 10, scale = 2, nullable = false)
    private BigDecimal quantity = BigDecimal.ZERO; // 初始化默认值

    /**
     * 最大容量（默认0）
     */
    @Column(name = "maxquantity", precision = 10, scale = 2, nullable = false)
    private BigDecimal maxQuantity = BigDecimal.ZERO; // 初始化默认值

    /**
     * 报警数量
     */
    @Column(name = "alarmqty", precision = 19, scale = 2) // PostgreSQL numeric 默认精度
    private BigDecimal alarmQty;

    /**
     * 科室ID
     */
    @Column(name = "departmentid", length = 18)
    private String departmentId;

    /**
     * 是否删除
     */
    @Column(name = "isdeleted")
    private Boolean isDeleted;

    /**
     * 描述信息
     */
    @Column(name = "description", length = 255)
    private String description;

    /**
     * 类型
     */
    @Column(name = "type")
    private Integer type;

    /**
     * 灯ID（备用字段，注意原表字段名是 lampeid，疑似笔误）
     */
    @Column(name = "lampeid", length = 18)
    private String lampeId;

    /**
     * 批次号
     */
    @Column(name = "lot", length = 32)
    private String lot;

    /**
     * 单位
     */
    @Column(name = "units")
    private Integer units;
}
