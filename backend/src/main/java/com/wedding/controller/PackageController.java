package com.wedding.controller;

import com.wedding.entity.Package;
import com.wedding.service.PackageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/package")
public class PackageController {

    @Autowired
    private PackageService packageService;

    @GetMapping("/list")
    public ResponseEntity<Map<String, Object>> list() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Package> packages = packageService.getAllPackages();
            result.put("code", 200);
            result.put("message", "success");
            result.put("data", packages);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取套餐列表失败：" + e.getMessage());
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            Package pkg = packageService.getPackageById(id);
            if (pkg != null) {
                result.put("code", 200);
                result.put("message", "success");
                result.put("data", pkg);
            } else {
                result.put("code", 404);
                result.put("message", "套餐不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取套餐详情失败：" + e.getMessage());
        }
        return ResponseEntity.ok(result);
    }
}
