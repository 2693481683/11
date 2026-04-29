package com.wedding.controller;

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
                result.put("message", "预约成功！我们会尽快与您联系确认。");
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
}
