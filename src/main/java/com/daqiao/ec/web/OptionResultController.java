package com.daqiao.ec.web;

import com.daqiao.ec.entity.OptionResult;
import com.daqiao.ec.repo.OptionResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/option_result")
public class OptionResultController {

    @Autowired
    private OptionResultRepository optionResultRepository;

    @GetMapping("/list")
    @ResponseBody
    @CrossOrigin
    public Result list(@RequestParam(name = "page", defaultValue = "0") int page,
                       @RequestParam(name = "size", defaultValue = "10") int size,
                       @RequestParam(value = "type", defaultValue = "3") String type) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("optionId"));
        Page<OptionResult> medicines = optionResultRepository.findAll(pageable);
        return Result.success(medicines.toList(), optionResultRepository.count());
    }

    @GetMapping("/list/cancelMedicine")
    @ResponseBody
    @CrossOrigin
    public Result listCancelMedicine(@RequestParam(name = "page", defaultValue = "0") int page,
                                     @RequestParam(name = "size", defaultValue = "10") int size,
                                     @RequestParam(value = "type", defaultValue = "3") String type) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("optionId"));
        Page<OptionResult> medicines = optionResultRepository.findByOptionType(pageable, 1);
        return Result.success(medicines.toList(), optionResultRepository.countByOptionType(1));
    }
}
