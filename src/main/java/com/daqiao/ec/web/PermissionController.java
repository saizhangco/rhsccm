package com.daqiao.ec.web;

import com.daqiao.ec.entity.PermissionWrapper;
import com.daqiao.ec.entity.Permissions;
import com.daqiao.ec.repo.PermissionsRepository;
import com.daqiao.ec.repo.UserRolesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.transaction.Transactional;
import java.util.*;

@RestController
@RequestMapping("/permission")
public class PermissionController {

    @Autowired
    private UserRolesRepository userRolesRepository;

    @Autowired
    private PermissionsRepository permissionsRepository;

    @GetMapping("/list")
    @ResponseBody
    public Result list() {
        Map<String, Permissions> permissionsMap = new HashMap<>();
        permissionsRepository.findAll().forEach(permission -> {
            permissionsMap.put(permission.getRoleId() + "," + permission.getFunctionId(), permission);
        });
        List<PermissionWrapper> list = new ArrayList<>();
        userRolesRepository.findAll().forEach(userRole -> {
            PermissionWrapper permissionsRepository = new PermissionWrapper();
            permissionsRepository.setRole(userRole.getDescription());
            permissionsRepository.setRoleId(userRole.getRoleid());
            permissionsRepository.setM00(getMxx(permissionsMap, userRole.getRoleid() + ",m00"));
            permissionsRepository.setM10(getMxx(permissionsMap, userRole.getRoleid() + ",m10"));
            permissionsRepository.setM11(getMxx(permissionsMap, userRole.getRoleid() + ",m11"));
            permissionsRepository.setM20(getMxx(permissionsMap, userRole.getRoleid() + ",m20"));
            permissionsRepository.setM30(getMxx(permissionsMap, userRole.getRoleid() + ",m30"));
            permissionsRepository.setM40(getMxx(permissionsMap, userRole.getRoleid() + ",m40"));
            permissionsRepository.setM50(getMxx(permissionsMap, userRole.getRoleid() + ",m50"));
            permissionsRepository.setM60(getMxx(permissionsMap, userRole.getRoleid() + ",m60"));
            permissionsRepository.setM70(getMxx(permissionsMap, userRole.getRoleid() + ",m70"));
            permissionsRepository.setM99(getMxx(permissionsMap, userRole.getRoleid() + ",m99"));
            list.add(permissionsRepository);
        });
        return Result.success(list, (long) list.size());
    }

    private String getMxx(Map<String, Permissions> map, String key) {
        Permissions permissions = map.get(key);
        if (permissions != null) {
            return permissions.getPermission();
        }
        return "";
    }

    @PostMapping("/update")
    @ResponseBody
    @Transactional
    public Result update(@RequestBody PermissionWrapper permissionWrapper) {
        if (!Objects.equals(permissionWrapper.getM00(), "")) {
            Permissions permissions = new Permissions();
            permissions.setRoleId(permissionWrapper.getRoleId());
            permissions.setFunctionId("m00");
            permissions.setPermission(permissionWrapper.getM00());
            permissionsRepository.save(permissions);
        }
        if (!Objects.equals(permissionWrapper.getM10(), "")) {
            Permissions permissions = new Permissions();
            permissions.setRoleId(permissionWrapper.getRoleId());
            permissions.setFunctionId("m10");
            permissions.setPermission(permissionWrapper.getM10());
            permissionsRepository.save(permissions);
        }
        if (!Objects.equals(permissionWrapper.getM20(), "")) {
            Permissions permissions = new Permissions();
            permissions.setRoleId(permissionWrapper.getRoleId());
            permissions.setFunctionId("m20");
            permissions.setPermission(permissionWrapper.getM20());
            permissionsRepository.save(permissions);
        }
        if (!Objects.equals(permissionWrapper.getM30(), "")) {
            Permissions permissions = new Permissions();
            permissions.setRoleId(permissionWrapper.getRoleId());
            permissions.setFunctionId("m30");
            permissions.setPermission(permissionWrapper.getM30());
            permissionsRepository.save(permissions);
        }
        if (!Objects.equals(permissionWrapper.getM40(), "")) {
            Permissions permissions = new Permissions();
            permissions.setRoleId(permissionWrapper.getRoleId());
            permissions.setFunctionId("m40");
            permissions.setPermission(permissionWrapper.getM40());
            permissionsRepository.save(permissions);
        }
        if (!Objects.equals(permissionWrapper.getM50(), "")) {
            Permissions permissions = new Permissions();
            permissions.setRoleId(permissionWrapper.getRoleId());
            permissions.setFunctionId("m50");
            permissions.setPermission(permissionWrapper.getM50());
            permissionsRepository.save(permissions);
        }
        return Result.success(new ArrayList<>(), 0L);
    }

}
