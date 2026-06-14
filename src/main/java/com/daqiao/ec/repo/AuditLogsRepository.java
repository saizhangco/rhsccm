package com.daqiao.ec.repo;

import com.daqiao.ec.entity.AuditLogs;
import com.daqiao.ec.entity.OptionResult;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface AuditLogsRepository extends PagingAndSortingRepository<AuditLogs, String> {
    Page<AuditLogs> findAllByTerminalIdAndActionTimeBetween(String terminalId, LocalDateTime startTime, LocalDateTime endTime, @NotNull Pageable pageable);
    Long countByTerminalIdAndActionTimeBetween(String terminalId, LocalDateTime startTime, LocalDateTime endTime);

    Page<AuditLogs> findAllByTerminalId(String terminalId, @NotNull Pageable pageable);
    Long countByTerminalId(String terminalId);
}
