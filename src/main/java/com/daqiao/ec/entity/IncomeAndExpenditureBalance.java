package com.daqiao.ec.entity;

import com.daqiao.ec.config.SystemEnv;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class IncomeAndExpenditureBalance extends Medicine {

    private String terminalId;
    private String date;
    private Integer getNumber;
    private Integer addNumber;
    private Integer otherNumber;


    public static IncomeAndExpenditureBalance instance(Medicine medicine) {
        IncomeAndExpenditureBalance instance = new IncomeAndExpenditureBalance();
        instance.setTerminalId(SystemEnv.getTerminalId());
        instance.setMedicineId(medicine.getMedicineId());
        instance.setScienceName(medicine.getScienceName());
        instance.setRfid(medicine.getRfid());
        return instance;
    }
}
