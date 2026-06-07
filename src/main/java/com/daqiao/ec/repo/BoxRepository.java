package com.daqiao.ec.repo;

import com.daqiao.ec.entity.Box;
import com.daqiao.ec.entity.BoxPk;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface BoxRepository extends PagingAndSortingRepository<Box, BoxPk> {
    List<Box> findAllById_TerminalId(String terminalId);

    Box getById_TerminalIdAndPointYAndPointX(String terminalId, Integer pointY, Integer pointX);

    List<Box> findById_TerminalIdAndPointYAndPointX(String terminalId, Integer pointY, Integer pointX);

    @Modifying(clearAutomatically = true)
    @Query(value = "UPDATE public.t_box SET width = :width WHERE boxid = :boxId AND terminalid = :terminalId", nativeQuery = true)
    int updateBox(@Param("width") Integer width, @Param("boxId") String boxId, @Param("terminalId") String terminalId);

    @Modifying
    @Query("update Box box set box.medicineId = :medicineId, box.maxQuantity = :maxQuantity, box.quantity = :quantity where box.id.boxId = :boxId and box.id.terminalId = :terminalId")
    int updateBox1(@Param("medicineId") String medicineId, @Param("maxQuantity") BigDecimal maxQuantity, @Param("quantity") BigDecimal quantity, @Param("boxId") String boxId, @Param("terminalId") String terminalId);
}
