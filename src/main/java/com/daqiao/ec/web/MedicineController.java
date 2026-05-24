package com.daqiao.ec.web;

import com.daqiao.ec.entity.Box;
import com.daqiao.ec.entity.BoxSetting;
import com.daqiao.ec.entity.Medicine;
import com.daqiao.ec.repo.BoxRepository;
import com.daqiao.ec.repo.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/medicine")
public class MedicineController {


    @Autowired
    private MedicineRepository medicineRepository;

    @Autowired
    private BoxRepository boxRepository;

    @GetMapping("/list")
    @ResponseBody
    @CrossOrigin
    public Result list(@Param("page") int page, @Param("size") int size, @Param("sort") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("medicineId"));
        Page<Medicine> medicines = medicineRepository.findAll(pageable);
        return Result.success(medicines.toList(), medicineRepository.count());
    }

    @PostMapping("")
    @ResponseBody
    @CrossOrigin
    public Result create(@RequestBody Medicine medicine) {
        medicine.setEmergencyDrug("N");
        medicine.setIsDeleted(false);
        medicine.setType(0);
        medicineRepository.save(medicine);
        return Result.success(new ArrayList<>(), 0L);
    }

    @PutMapping("")
    @ResponseBody
    @CrossOrigin
    public Result update(@RequestBody Medicine medicine) {
        Medicine medicine1 = medicineRepository.getMedicineByMedicineId(medicine.getMedicineId());
        medicine1.setProductName(medicine.getProductName());
        medicine1.setScienceName(medicine.getScienceName());
        medicine1.setBarcode(medicine.getBarcode());
        medicine1.setEfficiency(medicine.getEfficiency());
        medicine1.setDoseRoute(medicine.getDoseRoute());
        medicineRepository.save(medicine1);
        return Result.success(new ArrayList<>(), 0L);
    }

    @DeleteMapping("")
    @ResponseBody
    @CrossOrigin
    @Transactional
    public Result delete(@RequestParam(name = "id") String medicineId) {
        medicineRepository.deleteByMedicineId(medicineId);
        return Result.success(new ArrayList<>(), 0L);
    }
}
