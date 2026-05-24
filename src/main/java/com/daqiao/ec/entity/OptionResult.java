package com.daqiao.ec.entity;

import lombok.Data;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Type;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * 选项结果表实体类
 * 对应数据库表：public.t_optionresult
 */
@Data
@Entity
@Table(name = "t_optionresult", schema = "public") // 指定 schema 为 public
@DynamicInsert // 插入时只插入非空字段
@DynamicUpdate // 更新时只更新修改过的字段
public class OptionResult {

    /**
     * 医院编码
     */
    private String hospital;

    /**
     * 终端ID
     */
    private String terminalId;

    /**
     * 药品ID
     */
    private String medicineId;

    /**
     * 发药数量
     */
    private BigDecimal optionQty;

    /**
     * 发药时间
     */
    private LocalDateTime optionTime;

    /**
     * 病历号
     */
    private String chartNo;

    /**
     * 发药类型
     */
    private Integer optionType;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 订单数量
     */
    private BigDecimal orderQty;

    /**
     * 控制码
     */
    private String controlCode;

    /**
     * 修改时间
     */
    private LocalDateTime modifiedTime;

    /**
     * 药箱ID
     */
    private String boxId;

    /**
     * 操作人ID
     */
    private String userId;

    /**
     * 患者姓名
     */
    private String patientName;

    /**
     * 操作人ID2
     */
    private String userId2;

    /**
     * 发药流水号（主键）
     */
    @Id
    private String optionSn;

    /**
     * 药品名称
     */
    private String medicineName;

    /**
     * 床号
     */
    private String bedNo;

    /**
     * 批号信息（jsonb）
     */
//    @Column(name = "lot_info", columnDefinition = "jsonb")
//    private Map<String, Object> lotInfo;

    /**
     * 发药ID
     */
    private String optionId;

    // 无参构造
    public void TOptionresult() {
    }

    // 全参构造
    public void TOptionresult(String hospital, String terminalId, String medicineId, BigDecimal optionQty, LocalDateTime optionTime, String chartNo, Integer optionType, Integer status, BigDecimal orderQty, String controlCode, LocalDateTime modifiedTime, String boxId, String userId, String patientName, String userId2, String optionSn, String medicineName, String bedNo, Map lotInfo, String optionId) {
        this.hospital = hospital;
        this.terminalId = terminalId;
        this.medicineId = medicineId;
        this.optionQty = optionQty;
        this.optionTime = optionTime;
        this.chartNo = chartNo;
        this.optionType = optionType;
        this.status = status;
        this.orderQty = orderQty;
        this.controlCode = controlCode;
        this.modifiedTime = modifiedTime;
        this.boxId = boxId;
        this.userId = userId;
        this.patientName = patientName;
        this.userId2 = userId2;
        this.optionSn = optionSn;
        this.medicineName = medicineName;
        this.bedNo = bedNo;
//        this.lotInfo = lotInfo;
        this.optionId = optionId;
    }

    // getter & setter
    public String getHospital() {
        return hospital;
    }

    public void setHospital(String hospital) {
        this.hospital = hospital;
    }

    public String getTerminalId() {
        return terminalId;
    }

    public void setTerminalId(String terminalId) {
        this.terminalId = terminalId;
    }

    public String getMedicineId() {
        return medicineId;
    }

    public void setMedicineId(String medicineId) {
        this.medicineId = medicineId;
    }

    public BigDecimal getOptionQty() {
        return optionQty;
    }

    public void setOptionQty(BigDecimal optionQty) {
        this.optionQty = optionQty;
    }

    public LocalDateTime getOptionTime() {
        return optionTime;
    }

    public void setOptionTime(LocalDateTime optionTime) {
        this.optionTime = optionTime;
    }

    public String getChartNo() {
        return chartNo;
    }

    public void setChartNo(String chartNo) {
        this.chartNo = chartNo;
    }

    public Integer getOptionType() {
        return optionType;
    }

    public void setOptionType(Integer optionType) {
        this.optionType = optionType;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public BigDecimal getOrderQty() {
        return orderQty;
    }

    public void setOrderQty(BigDecimal orderQty) {
        this.orderQty = orderQty;
    }

    public String getControlCode() {
        return controlCode;
    }

    public void setControlCode(String controlCode) {
        this.controlCode = controlCode;
    }

    public LocalDateTime getModifiedTime() {
        return modifiedTime;
    }

    public void setModifiedTime(LocalDateTime modifiedTime) {
        this.modifiedTime = modifiedTime;
    }

    public String getBoxId() {
        return boxId;
    }

    public void setBoxId(String boxId) {
        this.boxId = boxId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getUserId2() {
        return userId2;
    }

    public void setUserId2(String userId2) {
        this.userId2 = userId2;
    }

    public String getOptionSn() {
        return optionSn;
    }

    public void setOptionSn(String optionSn) {
        this.optionSn = optionSn;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public String getBedNo() {
        return bedNo;
    }

    public void setBedNo(String bedNo) {
        this.bedNo = bedNo;
    }

    public String getOptionId() {
        return optionId;
    }

    public void setOptionId(String optionId) {
        this.optionId = optionId;
    }

    // toString
    @Override
    public String toString() {
        return "TOptionresult{" +
                "hospital='" + hospital + '\'' +
                ", terminalId='" + terminalId + '\'' +
                ", medicineId='" + medicineId + '\'' +
                ", optionQty=" + optionQty +
                ", optionTime=" + optionTime +
                ", chartNo='" + chartNo + '\'' +
                ", optionType=" + optionType +
                ", status=" + status +
                ", orderQty=" + orderQty +
                ", controlCode='" + controlCode + '\'' +
                ", modifiedTime=" + modifiedTime +
                ", boxId='" + boxId + '\'' +
                ", userId='" + userId + '\'' +
                ", patientName='" + patientName + '\'' +
                ", userId2='" + userId2 + '\'' +
                ", optionSn='" + optionSn + '\'' +
                ", medicineName='" + medicineName + '\'' +
                ", bedNo='" + bedNo + '\'' +
//                ", lotInfo=" + lotInfo +
                ", optionId='" + optionId + '\'' +
                '}';
    }
}
