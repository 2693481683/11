package com.wedding.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.wedding.entity.Reservation;

public interface ReservationService extends IService<Reservation> {
    boolean createReservation(Reservation reservation);
    Page<Reservation> getReservationsPage(int page, int size, String phone, String status);
    Reservation getReservationById(Long id);
    boolean updateReservationStatus(Long id, String status);
    boolean updateReservation(Long id, Reservation reservation);
    boolean deleteReservation(Long id);
}
