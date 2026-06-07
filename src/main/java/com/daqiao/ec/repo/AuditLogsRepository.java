package com.daqiao.ec.repo;

import com.daqiao.ec.entity.AuditLogs;
import com.daqiao.ec.entity.OptionResult;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditLogsRepository extends PagingAndSortingRepository<AuditLogs, String> {
    Page<AuditLogs> findAllByTerminalId(String terminalId, @NotNull Pageable pageable);
}
