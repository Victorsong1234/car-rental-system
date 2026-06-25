package com.zhiyao.carrental.repository;

import java.util.List;

import com.zhiyao.carrental.model.Car;
import com.zhiyao.carrental.model.CarType;
import com.zhiyao.carrental.model.Reservation;

public interface CarRepository {

    List<Car> findCarsByType(CarType type);

    List<Reservation> findReservationsByCar(Car car);

    void saveReservation(Reservation reservation);

    List<Reservation> findAllReservations();
}
