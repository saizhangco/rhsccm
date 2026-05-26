package com.daqiao.ec.web;

import com.daqiao.ec.entity.Box;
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
        List<Box> boxList = boxRepository.findAllByTerminalId("W01");
        return Result.success(boxList, (long) boxList.size());
    }

    @GetMapping("/split")
    @ResponseBody
    @Transactional
    public Result split(@RequestParam(name = "layerIndex") int layerIndex,
                        @RequestParam(name = "index") int index,
                        @RequestParam(value = "size") int size) {
        Box box = boxRepository.getByTerminalIdAndPointYAndPointX(
                "W01",
                30 * layerIndex, 30 * index);
        int width = box.getWidth();
        boxRepository.updateBox(4, box.getBoxId(), box.getTerminalId());
        for (int i = 4; i < width; i += 4) {
            int pointX = 30 * (index + i / 4);
            int pointY = 30 * layerIndex;
            java.util.List<Box> boxes = boxRepository.findByTerminalIdAndPointYAndPointX(
                    "W01",
                    pointY, pointX);
            if (boxes.isEmpty()) {
                Box newBox = new Box();
                String uuid = UUID.randomUUID().toString().replace("-", "");
                newBox.setBoxId(uuid.substring(0, 3));
                newBox.setTerminalId("W01");
                newBox.setWidth(4);
                newBox.setPointX(pointX);
                newBox.setPointY(pointY);
                newBox.setMedicineId(uuid.substring(0, 5));
                boxRepository.save(newBox);
            } else {
                box.setWidth(4);
                boxRepository.updateBox(4, box.getBoxId(), box.getTerminalId());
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
        for (int i = index; i < size; ) {
            int pointY = 30 * layerIndex;
            int pointX = 30 * i;
            List<Box> boxes = boxRepository.findByTerminalIdAndPointYAndPointX(
                    "W01",
                    pointY, pointX);
            Box box = boxes.get(0);
            int width = box.getWidth();
            if (i == index) {
                boxRepository.updateBox(4 * size, box.getBoxId(), box.getTerminalId());
            } else {
                boxRepository.updateBox(0, box.getBoxId(), box.getTerminalId());
            }
            i += width / 4;
        }
        return Result.success(null, 0L);
    }


    @GetMapping("/setting")
    @ResponseBody
    public Result setting() {
        Map<String, Medicine> medicineMap = new HashMap();
        medicineRepository.findAll().forEach(entity -> {
            medicineMap.put(entity.getMedicineId(), entity);
        });
        List<Box> boxList = boxRepository.findAllByTerminalId("W01");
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
                        String medicineName = "Unknown";
                        Medicine medicine = medicineMap.get(box.getMedicineId());
                        if(medicine != null) {
                            medicineName = medicine.getScienceName();
                        }
                        boxLayer.add(new BoxSetting(
                                String.format("%s(%s)", box.getBoxId(), box.getMedicineId()),
                                box.getWidth() / 4,
                                medicineName,
                                box.getQuantity(),
                                box.getMaxQuantity()));
                    } else {
                        boxLayer.add(new BoxSetting("", 0, "", BigDecimal.ZERO, BigDecimal.ZERO));
                    }
                }
                x += 30 * (box.getWidth() / 4);
                if(box.getWidth() == 0) {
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
    public Result contents(@Param("page") int page, @Param("size") int size) {
        List<Box> newBoxList = new ArrayList<>();
        List<Box> boxList = boxRepository.findAllByTerminalId("W01");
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
        for (int y = 0; y < 180; y += 30) {
            Map<Integer, Box> mapLayer = map.get(y);
            for (int x = 0; x < 180; ) {
                Box box = mapLayer.get(x);
                for (int z = 0; z < box.getWidth(); z += 4) {
                    if (z == 0) {
                        if (medicineMap.containsKey(box.getMedicineId())) {
                            box.setDescription(medicineMap.get(box.getMedicineId()).getProductName());
                        }
                        newBoxList.add(box);
                    }
                }
                x += 30 * (box.getWidth() / 4);
            }
        }
        int fromIndex = page * size;
        int toIndex = page * size + size;
        if (toIndex > newBoxList.size()) {
            toIndex = newBoxList.size();
        }
        return Result.success(newBoxList.subList(fromIndex, toIndex), (long) newBoxList.size());
    }

    @PutMapping("")
    @ResponseBody
    @CrossOrigin
    @Transactional
    public Result update(@RequestBody Box box) {
        boxRepository.updateBox1(box.getMedicineId(), box.getMaxQuantity(), box.getQuantity(), box.getBoxId(), "W01");
        return Result.success(new ArrayList<>(), 0L);
    }
}
