package com.daqiao.ec.entity;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 药品信息表实体类
 * 对应数据库表：public.t_medicine
 */
@Data
@Entity
@Table(name = "t_medicine", schema = "public")
public class Medicine implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 药品ID（主键）
     */
    @Id
    @Column(name = "medicineid", length = 64, nullable = false)
    private String medicineId;

    /**
     * RFID编号
     */
    @Column(name = "rfid", length = 18)
    private String rfid;

    /**
     * 药品学名
     */
    @Column(name = "sciencename", length = 255)
    private String scienceName;

    /**
     * 商品名
     */
    @Column(name = "productname", length = 255)
    private String productName;

    /**
     * 功效
     */
    @Column(name = "efficiency", length = 255)
    private String efficiency;

    /**
     * 药品类型（非空）
     */
    @Column(name = "type", nullable = false)
    private Integer type;

    /**
     * 生产厂家
     */
    @Column(name = "manufacturer", length = 255)
    private String manufacturer;

    /**
     * 过期日期
     */
    @Column(name = "expireddate")
    private LocalDateTime expiredDate;

    /**
     * 剂量单位
     */
    @Column(name = "doseunit", length = 50)
    private String doseUnit;

    /**
     * 给药途径
     */
    @Column(name = "doseroute", length = 50)
    private String doseRoute;

    /**
     * 是否删除（非空）
     */
    @Column(name = "isdeleted", nullable = false)
    private Boolean isDeleted;

    /**
     * 描述信息
     */
    @Column(name = "description", length = 255)
    private String description;

    /**
     * 药品图片（文本类型）
     */
//    @Column(name = "photo", columnDefinition = "TEXT")
//    private String photo;

    /**
     * 包装类型
     */
    @Column(name = "packagetype", length = 64)
    private String packageType;

    /**
     * 急救药品标识（非空）
     */
    @Column(name = "emergencydrug", length = 1, nullable = false)
    private String emergencyDrug;

    /**
     * 品牌代码
     */
    @Column(name = "brandcode", length = 1)
    private String brandCode;

    /**
     * NCKU9编码
     */
    @Column(name = "ncku9", length = 20)
    private String ncku9;

    /**
     * 条形码
     */
    @Column(name = "barcode", length = 20)
    private String barcode;

    /**
     * 管制类型（默认NULL）
     */
    @Column(name = "control", length = 8)
    private String control;

    /**
     * 批次号（默认NULL）
     */
    @Column(name = "lot", length = 32)
    private String lot;

    /**
     * 确认类型
     */
    @Column(name = "confirmtype")
    private Integer confirmType;

    /**
     * 用药频率（默认NULL）
     */
    @Column(name = "freq", length = 16)
    private String freq;
}
