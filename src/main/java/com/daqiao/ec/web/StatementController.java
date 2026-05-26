package com.daqiao.ec.web;

import com.daqiao.ec.entity.AuditLogs;
import com.daqiao.ec.entity.DrugConsumption;
import com.daqiao.ec.entity.IncomeAndExpenditureBalance;
import com.daqiao.ec.repo.AuditLogsRepository;
import com.daqiao.ec.repo.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/statement")
public class StatementController {

    @Autowired
    private MedicineRepository medicineRepository;

    @Autowired
    private AuditLogsRepository auditLogsRepository;

    @GetMapping("/income_and_expenditure_balance")
    @ResponseBody
    @CrossOrigin
    public Result incomeAndExpenditureBalance(@Param("page") int page, @Param("size") int size, @Param("sort") String sortBy) {
        List<IncomeAndExpenditureBalance> list = new ArrayList<>();
        Pageable pageable = PageRequest.of(page, size);
        medicineRepository.findAll(pageable).forEach(entity -> {
            IncomeAndExpenditureBalance instance = IncomeAndExpenditureBalance.instance(entity);
            instance.setDate("xxxx");
            instance.setGetNumber(0);
            instance.setAddNumber(0);
            instance.setOtherNumber(0);
            list.add(instance);
        });
        return Result.success(list, medicineRepository.count());
    }

    @GetMapping("/drug_consumption_daily_report")
    @ResponseBody
    @CrossOrigin
    public Result drugConsumptionDailyReport(@Param("page") int page, @Param("size") int size, @Param("sort") String sortBy) {
        List<DrugConsumption> list = new ArrayList<>();
        Pageable pageable = PageRequest.of(page, size);
        medicineRepository.findAll(pageable).forEach(entity -> {
            DrugConsumption instance = DrugConsumption.instance(entity);
            instance.setEveryMonth(0);
            instance.setTotal(0);
            instance.setAverageMonthlyUsage(0);
            instance.setAverageDayUsage(0);
            list.add(instance);
        });
        return Result.success(list, medicineRepository.count());
    }

    @GetMapping("/operation_record_report")
    @ResponseBody
    @CrossOrigin
    public Result operationRecordReport(@Param("page") int page, @Param("size") int size, @Param("sort") String sortBy) {
        List<AuditLogs> list = new ArrayList<>();
        Pageable pageable = PageRequest.of(page, size);
        auditLogsRepository.findAll(pageable).forEach(list::add);
        return Result.success(list, auditLogsRepository.count());
    }
}
