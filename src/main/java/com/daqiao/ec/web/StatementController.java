package com.daqiao.ec.web;

import com.daqiao.ec.config.SystemEnv;
import com.daqiao.ec.entity.AuditLogs;
import com.daqiao.ec.entity.Box;
import com.daqiao.ec.entity.DrugConsumption;
import com.daqiao.ec.entity.IncomeAndExpenditureBalance;
import com.daqiao.ec.repo.AuditLogsRepository;
import com.daqiao.ec.repo.BoxRepository;
import com.daqiao.ec.repo.MedicineRepository;
import com.daqiao.ec.util.TimeUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/statement")
public class StatementController {

    @Autowired
    private MedicineRepository medicineRepository;

    @Autowired
    private AuditLogsRepository auditLogsRepository;

    @Autowired
    private BoxRepository boxRepository;

    @GetMapping("/income_and_expenditure_balance")
    @ResponseBody
    @CrossOrigin
    public Result incomeAndExpenditureBalance(
            @RequestParam("page") int page,
            @RequestParam("pageSize") int size) {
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
    public Result drugConsumptionDailyReport(@RequestParam("page") int page,
                                             @RequestParam("pageSize") int size,
                                             @RequestParam(value = "terminalId", defaultValue = "") String terminalId,
                                             @RequestParam(value = "startDate", defaultValue = "") String fromDate,
                                             @RequestParam(value = "endDate", defaultValue = "") String toDate) {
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
    public Result operationRecordReport(@RequestParam("page") int page,
                                        @RequestParam("pageSize") int size,
                                        @RequestParam(value = "type", defaultValue = "3") String type,
                                        @RequestParam(value = "terminalId", defaultValue = "") String terminalId,
                                        @RequestParam(value = "startDate", defaultValue = "") String fromDate,
                                        @RequestParam(value = "endDate", defaultValue = "") String toDate) {
        List<AuditLogs> list = new ArrayList<>();
        Pageable pageable = PageRequest.of(page, size);
        if (StringUtils.hasText(fromDate) && StringUtils.hasText(toDate)) {
            Timestamp from = TimeUtil.getTimestampFromString(fromDate);
            Timestamp to = TimeUtil.getTimestampFromString(toDate);
            Page<AuditLogs> page1 = auditLogsRepository.findAllByTerminalIdAndActionTimeBetween(terminalId, from.toLocalDateTime(), to.toLocalDateTime(), pageable);
            list.addAll(page1.getContent());
            return Result.success(list, auditLogsRepository.countByTerminalIdAndActionTimeBetween(terminalId, from.toLocalDateTime(), to.toLocalDateTime()));
        }
        Page<AuditLogs> page1 = auditLogsRepository.findAllByTerminalId(terminalId, pageable);
        list.addAll(page1.getContent());
        return Result.success(list, auditLogsRepository.countByTerminalId(terminalId));
    }
}
