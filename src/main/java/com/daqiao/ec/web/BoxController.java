package com.daqiao.ec.web;

import com.daqiao.ec.config.SystemEnv;
import com.daqiao.ec.entity.Box;
import com.daqiao.ec.entity.BoxPk;
import com.daqiao.ec.entity.BoxSetting;
import com.daqiao.ec.entity.Medicine;
import com.daqiao.ec.repo.BoxRepository;
import com.daqiao.ec.repo.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import javax.transaction.Transactional;
import java.math.BigDecimal;
import java.util.*;

@RestController
@RequestMapping("/box")
public class BoxController {

    @Autowired
    private BoxRepository boxRepository;

    @Autowired
    private MedicineRepository medicineRepository;

    @GetMapping("/list")
    @ResponseBody
    public Result list() {
        List<Box> boxList = boxRepository.findAllById_TerminalId(SystemEnv.getTerminalId());
        return Result.success(boxList, (long) boxList.size());
    }

    @GetMapping("/split")
    @ResponseBody
    @Transactional
    public Result split(@RequestParam(name = "layerIndex") int layerIndex,
                        @RequestParam(name = "index") int index,
                        @RequestParam(value = "size") int size) {
        Box box = boxRepository.getById_TerminalIdAndPointYAndPointX(
                SystemEnv.getTerminalId(),
                30 * layerIndex, 30 * index);
        int width = box.getWidth();
        System.out.printf("update t_box set width = %d where boxid= '%s' and terminalid = '%s'\n", 4, box.getId().getBoxId(), box.getId().getTerminalId());
        boxRepository.updateBox(4, box.getId().getBoxId(), box.getId().getTerminalId());
        for (int i = 4; i < width; i += 4) {
            int pointX = 30 * (index + i / 4);
            int pointY = 30 * layerIndex;
            java.util.List<Box> boxes = boxRepository.findById_TerminalIdAndPointYAndPointX(
                    SystemEnv.getTerminalId(),
                    pointY, pointX);
            if (!boxes.isEmpty()) {
                box = boxes.get(0);
                box.setWidth(4);
                System.out.printf("update t_box set width = %d where boxid= '%s' and terminalid = '%s'\n", 4, box.getId().getBoxId(), box.getId().getTerminalId());
                boxRepository.updateBox(4, box.getId().getBoxId(), box.getId().getTerminalId());
            }
        }
        return Result.success(null, 0L);
    }

    @GetMapping("/merge")
    @ResponseBody
    @Transactional
    public Result merge(@RequestParam(name = "layerIndex") int layerIndex,
                        @RequestParam(name = "index") int index,
                        @RequestParam(value = "size") int size) {
        for (int i = index; i < size + index; ) {
            int pointY = 30 * layerIndex;
            int pointX = 30 * i;
            List<Box> boxes = boxRepository.findById_TerminalIdAndPointYAndPointX(
                    SystemEnv.getTerminalId(),
                    pointY, pointX);
            Box box = boxes.get(0);
            int width = box.getWidth();
            if (i == index) {
                boxRepository.updateBox(4 * size, box.getId().getBoxId(), box.getId().getTerminalId());
            }
            i += width / 4;
        }
        return Result.success(null, 0L);
    }


    @GetMapping("/queryMedicineIdList")
    @ResponseBody
    public Result queryMedicineIdList() {
        List<String> medicineIdList = new ArrayList<>();
        medicineRepository.findAll().forEach(entity -> {
            medicineIdList.add(entity.getMedicineId());
        });
        return Result.success(medicineIdList, (long) medicineIdList.size());
    }

    @GetMapping("/queryTerminalIdList")
    @ResponseBody
    public Result queryTerminalIdList() {
        List<String> terminalIdList = new ArrayList<>();
        terminalIdList.add("WO1");
        return Result.success(terminalIdList, (long) terminalIdList.size());
    }

    @GetMapping("/setting")
    @ResponseBody
    @Transactional
    public Result setting() {
        Map<String, Medicine> medicineMap = new HashMap();
        medicineRepository.findAll().forEach(entity -> {
            medicineMap.put(entity.getMedicineId(), entity);
        });
        List<Box> boxList = boxRepository.findAllById_TerminalId(SystemEnv.getTerminalId());
        Map<Integer, Map<Integer, Box>> map = new HashMap<Integer, Map<Integer, Box>>();
        for (Box box : boxList) {
            if (!map.containsKey(box.getPointY())) {
                Map<Integer, Box> mapLayer = new HashMap<>();
                mapLayer.put(box.getPointX(), box);
                map.put(box.getPointY(), mapLayer);
            } else {
                map.get(box.getPointY()).put(box.getPointX(), box);
            }
        }
        List<List<BoxSetting>> boxSettings = new ArrayList<>();
        for (int y = 0; y < 180; y += 30) {
            List<BoxSetting> boxLayer = new ArrayList<>();
            Map<Integer, Box> mapLayer = map.get(y);
            for (int x = 0; x < 180; ) {
                Box box = mapLayer.get(x);
                for (int z = 0; z < box.getWidth(); z += 4) {
                    if (z == 0) {
                        Box box1 = box;
                        if (box.getWidth() == 8 || box.getWidth() == 12) {
                            if (mapLayer.get(x + 30) != null) {
                                box1 = mapLayer.get(x + 30);
                            }
                        }
                        String medicineName = "Unknown";
                        Medicine medicine = medicineMap.get(box1.getMedicineId());
                        if (medicine != null) {
                            medicineName = medicine.getScienceName();
                        }
                        boxLayer.add(new BoxSetting(
                                String.format("%s(%s)", box1.getId().getBoxId(), box1.getMedicineId()),
                                box.getWidth() / 4,
                                box1.getMedicineId(),
                                medicineName,
                                box1.getQuantity(),
                                box1.getMaxQuantity()));
                    } else {
                        boxLayer.add(new BoxSetting("", 0, "", "", BigDecimal.ZERO, BigDecimal.ZERO));
                    }
                }
                x += 30 * (box.getWidth() / 4);
                if (box.getWidth() == 0) {
                    x += 30;
                }
            }
            boxSettings.add(boxLayer);
        }
        return Result.success(boxSettings, (long) boxSettings.size());
    }

    @GetMapping("/medicine/contents")
    @ResponseBody
    @CrossOrigin
    public Result contents(@RequestParam("page") int page, @RequestParam("pageSize") int size) {
        List<Box> newBoxList = new ArrayList<>();
        List<Box> boxList = boxRepository.findAllById_TerminalId(SystemEnv.getTerminalId());
        Map<String, Medicine> medicineMap = new HashMap();
        medicineRepository.findAll().forEach(entity -> {
            medicineMap.put(entity.getMedicineId(), entity);
        });
        Map<Integer, Map<Integer, Box>> map = new HashMap<Integer, Map<Integer, Box>>();
        for (Box box : boxList) {
            if (!map.containsKey(box.getPointY())) {
                Map<Integer, Box> mapLayer = new HashMap<>();
                mapLayer.put(box.getPointX(), box);
                map.put(box.getPointY(), mapLayer);
            } else {
                map.get(box.getPointY()).put(box.getPointX(), box);
            }
        }
        Map<Integer, Box> mapLayer = map.get(30 * page);
        for (int x = 0; x < 180; ) {
            if (!mapLayer.containsKey(x)) {
                continue;
            }
            Box box = mapLayer.get(x);
            for (int z = 0; z < box.getWidth(); z += 4) {
                if (z == 0) {
                    Box box1 = box;
                    if (box.getWidth() == 8 || box.getWidth() == 12) {
                        if (mapLayer.get(x + 30) != null) {
                            box1 = mapLayer.get(x + 30);
                        }
                    }
                    if (medicineMap.containsKey(box1.getMedicineId())) {
                        box1.setDescription(medicineMap.get(box1.getMedicineId()).getProductName());
                    }
                    newBoxList.add(box1);
                }
            }
            x += 30 * (box.getWidth() / 4);
            if (box.getWidth() == 0) {
                x += 30;
            }
        }
//        int fromIndex = page * size;
//        int toIndex = page * size + size;
//        if (toIndex > newBoxList.size()) {
//            toIndex = newBoxList.size();
//        }
        return Result.success(newBoxList, (long) newBoxList.size());
    }

    @PutMapping("")
    @ResponseBody
    @CrossOrigin
    @Transactional
    public Result update(@RequestBody Box box) {
        boxRepository.updateBox1(box.getMedicineId(), box.getMaxQuantity(), box.getQuantity(), box.getId().getBoxId(), SystemEnv.getTerminalId());
        return Result.success(new ArrayList<>(), 0L);
    }
}
