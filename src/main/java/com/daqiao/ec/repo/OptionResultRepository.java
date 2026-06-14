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
    Page<OptionResult> findAllByTerminalIdAndOptionType(String terminalId, Integer optionType, @NotNull Pageable pageable);

    Page<OptionResult> findAllByTerminalIdAndOptionTypeAndOptionTimeBetween(String terminalId, Integer optionTime, LocalDateTime startTime, LocalDateTime endTime, @NotNull Pageable pageable);

    Long countByTerminalIdAndOptionTypeAndOptionTimeBetween(String terminalId, Integer optionType, LocalDateTime startTime, LocalDateTime endTime);

    Page<OptionResult> findByOptionType(@NotNull Pageable pageable, Integer optiontype);

    Long countByTerminalIdAndOptionType(String terminalId, Integer optionType);
}
