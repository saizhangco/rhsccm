package com.daqiao.ec.entity;

import lombok.Data;

@Data
public class DrugConsumption extends Medicine {

    private Integer everyMonth;
    private Integer total;
    private Integer averageMonthlyUsage;
    private Integer averageDayUsage;


    public static DrugConsumption instance(Medicine medicine) {
        DrugConsumption instance = new DrugConsumption();
        instance.setMedicineId(medicine.getMedicineId());
        instance.setScienceName(medicine.getScienceName());
        return instance;
    }
}
