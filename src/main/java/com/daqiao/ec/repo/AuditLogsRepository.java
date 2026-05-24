package com.daqiao.ec.repo;

import com.daqiao.ec.entity.AuditLogs;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditLogsRepository extends PagingAndSortingRepository<AuditLogs, String> {
}
