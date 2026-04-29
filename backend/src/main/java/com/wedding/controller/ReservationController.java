package com.wedding.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wedding.entity.Reservation;
import com.wedding.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/reservation")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @PostMapping("/create")
    public ResponseEntity<Map<String, Object>> create(@RequestBody Reservation reservation) {
        Map<String, Object> result = new HashMap<>();
        try {
            if (reservation.getName() == null || reservation.getName().isEmpty()) {
                result.put("code", 400);
                result.put("message", "请输入姓名");
                return ResponseEntity.ok(result);
            }
            if (reservation.getPhone() == null || reservation.getPhone().isEmpty()) {
                result.put("code", 400);
                result.put("message", "请输入联系电话");
                return ResponseEntity.ok(result);
            }
            if (reservation.getShootingDate() == null) {
                result.put("code", 400);
                result.put("message", "请选择拍摄日期");
                return ResponseEntity.ok(result);
            }
            
            boolean success = reservationService.createReservation(reservation);
            if (success) {
                result.put("code", 200);
                result.put("message", "预约成功！预约单号：" + reservation.getId() + "，我们会尽快与您联系确认。");
                result.put("data", reservation);
            } else {
                result.put("code", 500);
                result.put("message", "预约失败，请稍后重试");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "预约失败：" + e.getMessage());
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/page")
    public ResponseEntity<Map<String, Object>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) String status) {
        Map<String, Object> result = new HashMap<>();
        try {
            Page<Reservation> pageResult = reservationService.getReservationsPage(page, size, phone, status);
            result.put("code", 200);
            result.put("message", "success");
            result.put("data", pageResult);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取预约列表失败：" + e.getMessage());
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getById(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            Reservation reservation = reservationService.getReservationById(id);
            if (reservation != null) {
                result.put("code", 200);
                result.put("message", "success");
                result.put("data", reservation);
            } else {
                result.put("code", 404);
                result.put("message", "预约不存在");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取预约详情失败：" + e.getMessage());
        }
        return ResponseEntity.ok(result);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(
            @PathVariable Long id,
            @RequestBody Reservation reservation) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = reservationService.updateReservation(id, reservation);
            if (success) {
                result.put("code", 200);
                result.put("message", "更新成功");
            } else {
                result.put("code", 500);
                result.put("message", "更新失败");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "更新失败：" + e.getMessage());
        }
        return ResponseEntity.ok(result);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Map<String, Object>> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = reservationService.updateReservationStatus(id, status);
            if (success) {
                result.put("code", 200);
                result.put("message", "状态更新成功");
            } else {
                result.put("code", 500);
                result.put("message", "状态更新失败");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "状态更新失败：" + e.getMessage());
        }
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> delete(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = reservationService.deleteReservation(id);
            if (success) {
                result.put("code", 200);
                result.put("message", "删除成功");
            } else {
                result.put("code", 500);
                result.put("message", "删除失败");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "删除失败：" + e.getMessage());
        }
        return ResponseEntity.ok(result);
    }
}
