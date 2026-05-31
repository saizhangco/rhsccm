package com.daqiao.ec.entity;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class BoxSetting {
    private String name;
    private int box;
    private String medicineId;
    private String medicineName;
    private BigDecimal quantity;
    private BigDecimal maxQuantity;
}
