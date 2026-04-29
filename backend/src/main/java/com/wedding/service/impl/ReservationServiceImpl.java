package com.wedding.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wedding.entity.Reservation;
import com.wedding.mapper.ReservationMapper;
import com.wedding.service.ReservationService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;

@Service
public class ReservationServiceImpl extends ServiceImpl<ReservationMapper, Reservation> implements ReservationService {

    @Override
    public boolean createReservation(Reservation reservation) {
        if (reservation.getStatus() == null) {
            reservation.setStatus("待确认");
        }
        return save(reservation);
    }

    @Override
    public Page<Reservation> getReservationsPage(int page, int size, String phone, String status) {
        Page<Reservation> pageParam = new Page<>(page, size);
        LambdaQueryWrapper<Reservation> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(phone)) {
            wrapper.like(Reservation::getPhone, phone);
        }
        if (StringUtils.hasText(status)) {
            wrapper.eq(Reservation::getStatus, status);
        }
        
        wrapper.orderByDesc(Reservation::getCreateTime);
        return page(pageParam, wrapper);
    }

    @Override
    public Reservation getReservationById(Long id) {
        return getById(id);
    }

    @Override
    public boolean updateReservationStatus(Long id, String status) {
        LambdaUpdateWrapper<Reservation> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(Reservation::getId, id)
               .set(Reservation::getStatus, status)
               .set(Reservation::getUpdateTime, LocalDateTime.now());
        return update(wrapper);
    }

    @Override
    public boolean updateReservation(Long id, Reservation reservation) {
        reservation.setId(id);
        reservation.setUpdateTime(LocalDateTime.now());
        return updateById(reservation);
    }

    @Override
    public boolean deleteReservation(Long id) {
        return removeById(id);
    }
}
