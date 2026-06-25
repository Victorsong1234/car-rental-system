package com.zhiyao.carrental.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.zhiyao.carrental.model.Car;
import com.zhiyao.carrental.model.CarType;
import com.zhiyao.carrental.model.Reservation;

public class InMemoryCarRepository implements CarRepository {
    private final List<Car> cars = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();

    public InMemoryCarRepository() {
        cars.add(new Car("SEDAN-1", CarType.SEDAN));
        cars.add(new Car("SEDAN-2", CarType.SEDAN));

        cars.add(new Car("SUV-1", CarType.SUV));
        cars.add(new Car("SUV-2", CarType.SUV));

        cars.add(new Car("VAN-1", CarType.VAN));
    }

    @Override
    public List<Car> findCarsByType(CarType type) {
        return cars.stream()
                .filter(car -> car.getType() == type)
                .collect(Collectors.toList());
    }

    @Override
    public List<Reservation> findReservationsByCar(Car car) {
        return reservations.stream()
                .filter(reservation -> reservation.getCar().equals(car))
                .collect(Collectors.toList());
    }

    @Override
    public void saveReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    @Override
    public List<Reservation> findAllReservations() {
        return new ArrayList<>(reservations);
    }

}
