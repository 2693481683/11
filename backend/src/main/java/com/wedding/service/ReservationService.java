package com.wedding.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wedding.entity.Reservation;

public interface ReservationService extends IService<Reservation> {
    boolean createReservation(Reservation reservation);
}
