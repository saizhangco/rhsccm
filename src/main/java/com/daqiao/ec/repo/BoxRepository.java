package com.daqiao.ec.repo;

import com.daqiao.ec.entity.Box;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface BoxRepository extends PagingAndSortingRepository<Box, String> {
    List<Box> findAllByTerminalId(String terminalId);

    Box getByTerminalIdAndPointYAndPointX(String terminalId, Integer pointY, Integer pointX);

    List<Box> findByTerminalIdAndPointYAndPointX(String terminalId, Integer pointY, Integer pointX);

    Box findBoxByTerminalIdAndBoxId(String terminalId, String boxId);

    @Modifying
    @Query("update Box box set box.width = :width where box.boxId = :boxId and box.terminalId = :terminalId")
    int updateBox(Integer width, String boxId, String terminalId);

    @Modifying
    @Query("update Box box set box.medicineId = :medicineId, box.maxQuantity = :maxQuantity, box.quantity = :quantity where box.boxId = :boxId and box.terminalId = :terminalId")
    int updateBox1(String medicineId, BigDecimal maxQuantity, BigDecimal quantity, String boxId, String terminalId);
}
