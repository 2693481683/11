package com.wedding.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wedding.entity.Reservation;
import com.wedding.mapper.ReservationMapper;
import com.wedding.service.ReservationService;
import org.springframework.stereotype.Service;

@Service
public class ReservationServiceImpl extends ServiceImpl<ReservationMapper, Reservation> implements ReservationService {

    @Override
    public boolean createReservation(Reservation reservation) {
        if (reservation.getStatus() == null) {
            reservation.setStatus("待确认");
        }
        return save(reservation);
    }
}
