package com.daqiao.ec.repo;

import com.daqiao.ec.entity.Permissions;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PermissionsRepository extends PagingAndSortingRepository<Permissions, String> {
}
