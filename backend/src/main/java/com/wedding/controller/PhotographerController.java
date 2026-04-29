package com.wedding.controller;

import com.wedding.entity.Photographer;
import com.wedding.service.PhotographerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/photographer")
public class PhotographerController {

    @Autowired
    private PhotographerService photographerService;

    @GetMapping("/list")
    public ResponseEntity<Map<String, Object>> list() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<Photographer> photographers = photographerService.getAllPhotographers();
            result.put("code", 200);
            result.put("message", "success");
            result.put("data", photographers);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取摄影师列表失败：" + e.getMessage());
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            Photographer photographer = photographerService.getPhotographerById(id);
            if (photographer != null) {
                result.put("code", 200);
                result.put("message", "success");
                result.put("data", photographer);
            } else {
                result.put("code", 404);
                result.put("message", "摄影师不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取摄影师详情失败：" + e.getMessage());
        }
        return ResponseEntity.ok(result);
    }
}
