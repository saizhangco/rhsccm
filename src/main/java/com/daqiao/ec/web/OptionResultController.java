package com.daqiao.ec.web;

import com.daqiao.ec.entity.OptionResult;
import com.daqiao.ec.repo.OptionResultRepository;
import com.daqiao.ec.util.TimeUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;

@RestController
@RequestMapping("/option_result")
public class OptionResultController {

    @Autowired
    private OptionResultRepository optionResultRepository;

    @GetMapping("/list")
    @ResponseBody
    @CrossOrigin
    public Result list(@RequestParam(name = "page", defaultValue = "0") int page,
                       @RequestParam(name = "pageSize", defaultValue = "10") int size,
                       @RequestParam(value = "terminalId", defaultValue = "") String terminalId,
                       @RequestParam(value = "startDate", defaultValue = "") String fromDate,
                       @RequestParam(value = "endDate", defaultValue = "") String toDate) {
        System.out.println(terminalId);
        Pageable pageable = PageRequest.of(page, size, Sort.by("optionId"));
        if (StringUtils.hasText(fromDate) && StringUtils.hasText(toDate)) {
            System.out.println(fromDate);
            System.out.println(toDate);
            Timestamp from = TimeUtil.getTimestampFromString(fromDate);
            Timestamp to = TimeUtil.getTimestampFromString(toDate);
            Page<OptionResult> medicines = optionResultRepository.findAllByOptionTimeBetween(from.toLocalDateTime(), to.toLocalDateTime(), pageable);
            return Result.success(medicines.toList(), optionResultRepository.countByOptionTimeBetween(from.toLocalDateTime(), to.toLocalDateTime()));
        } else {
            Page<OptionResult> medicines = optionResultRepository.findAll(pageable);
            return Result.success(medicines.toList(), optionResultRepository.count());
        }
    }

    @GetMapping("/list/cancelMedicine")
    @ResponseBody
    @CrossOrigin
    public Result listCancelMedicine(@RequestParam(name = "page", defaultValue = "0") int page,
                                     @RequestParam(name = "pageSize", defaultValue = "10") int size,
                                     @RequestParam(value = "type", defaultValue = "3") String type,
                                     @RequestParam(value = "terminalId", defaultValue = "") String terminalId,
                                     @RequestParam(value = "startDate", defaultValue = "") String fromDate,
                                     @RequestParam(value = "endDate", defaultValue = "") String toDate) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("optionId"));
        if (StringUtils.hasText(fromDate) && StringUtils.hasText(toDate)) {
            System.out.println(fromDate);
            System.out.println(toDate);
            Timestamp from = TimeUtil.getTimestampFromString(fromDate);
            Timestamp to = TimeUtil.getTimestampFromString(toDate);
            Page<OptionResult> medicines = optionResultRepository.findAllByOptionTimeBetween(from.toLocalDateTime(), to.toLocalDateTime(), pageable);
            return Result.success(medicines.toList(), optionResultRepository.countByOptionTimeBetween(from.toLocalDateTime(), to.toLocalDateTime()));
        } else {
            Page<OptionResult> medicines = optionResultRepository.findByOptionType(pageable, 1);
            return Result.success(medicines.toList(), optionResultRepository.countByOptionType(1));
        }
    }
}
