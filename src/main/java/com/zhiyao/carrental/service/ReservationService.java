package com.zhiyao.carrental.service;

import java.time.LocalDateTime;
import java.util.List;

import com.zhiyao.carrental.exception.NoCarAvailableException;
import com.zhiyao.carrental.model.Car;
import com.zhiyao.carrental.model.CarType;
import com.zhiyao.carrental.model.Reservation;
import com.zhiyao.carrental.repository.CarRepository;

public class ReservationService {
    private final CarRepository carRepository;

    public ReservationService(CarRepository carRepository) {
        if (carRepository == null) {
            throw new IllegalArgumentException("CarRepository cannot be null");
        }
        this.carRepository = carRepository;
    }

    public Reservation reserveCar(CarType type, LocalDateTime startDateTime, int numberOfDays) {
        if (type == null) {
            throw new IllegalArgumentException("CarType cannot be null");
        }
        if (startDateTime == null) {
            throw new IllegalArgumentException("Start date and end date cannot be null");
        }
        if (numberOfDays <= 0) {
            throw new IllegalArgumentException("Number of days must be greater than zero");
        }

        LocalDateTime requestEndDateTime = startDateTime.plusDays(numberOfDays);
        List<Car> carsOfRequestedType = carRepository.findCarsByType(type);

        for (Car car : carsOfRequestedType) {
            if (isCarAvailable(car, startDateTime, requestEndDateTime)) {
                Reservation reservation = new Reservation(car, startDateTime, numberOfDays);
                carRepository.saveReservation(reservation);
                return reservation;
            }
        }
        throw new NoCarAvailableException("No available cars of type " + type + " for the requested period.");
    }

    private boolean isCarAvailable(Car car, LocalDateTime requestStart, LocalDateTime requestEnd) {
        List<Reservation> existingReservations = carRepository.findReservationsByCar(car);
        for (Reservation reservation : existingReservations) {
            if (reservation.overlaps(requestStart, requestEnd)) {
                return false;
            }
        }
        return true;
    }
}
