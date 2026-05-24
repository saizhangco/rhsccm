package com.daqiao.ec.repo;

import com.daqiao.ec.entity.UserRoles;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRolesRepository extends PagingAndSortingRepository<UserRoles, String> {
}
