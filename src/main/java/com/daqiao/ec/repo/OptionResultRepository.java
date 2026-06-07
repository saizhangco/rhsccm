package com.daqiao.ec.repo;

import com.daqiao.ec.entity.OptionResult;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface OptionResultRepository extends PagingAndSortingRepository<OptionResult, String> {
    Page<OptionResult> findAllByTerminalId(String terminalId, @NotNull Pageable pageable);
    Page<OptionResult> findAllByTerminalIdAndOptionTimeBetween(String terminalId, LocalDateTime startTime, LocalDateTime endTime, @NotNull Pageable pageable);
    Long countByTerminalIdAndOptionTimeBetween(String terminalId, LocalDateTime startTime, LocalDateTime endTime);
    Page<OptionResult> findByOptionType(@NotNull Pageable pageable, Integer optiontype);
    Long countByTerminalIdAndOptionType(String terminalId, Integer optiontype);
}
