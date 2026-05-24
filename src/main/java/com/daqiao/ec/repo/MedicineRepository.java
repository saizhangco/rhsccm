package com.daqiao.ec.repo;

import com.daqiao.ec.entity.Medicine;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicineRepository extends PagingAndSortingRepository<Medicine, String>{
    Page<Medicine> findAll(@NotNull Pageable pageable);
    int deleteByMedicineId(String medicineId);
    Medicine getMedicineByMedicineId(String medicineId);
}
