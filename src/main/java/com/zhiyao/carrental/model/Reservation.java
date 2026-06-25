package com.zhiyao.carrental.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Reservation {
    private final String reservationId;
    private final Car car;
    private final LocalDateTime startDateTime;
    private final LocalDateTime endDateTime;

    public Reservation(Car car, LocalDateTime startDateTime, int numberOfDays) {
        if (car == null) {
            throw new IllegalArgumentException("Car cannot be null");
        }

        if (startDateTime == null) {
            throw new IllegalArgumentException("Start date and end date cannot be null");
        }

        if (numberOfDays <= 0) {
            throw new IllegalArgumentException("Number of days must be greater than zero");
        }
        this.reservationId = UUID.randomUUID().toString();
        this.car = car;
        this.startDateTime = startDateTime;
        this.endDateTime = startDateTime.plusDays(numberOfDays);
    }

    public String getReservationId() {
        return reservationId;
    }

    public Car getCar() {
        return car;
    }

    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }

    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }

    public boolean overlaps(LocalDateTime requestStart, LocalDateTime requestEnd) {
        return requestStart.isBefore(this.endDateTime)
                && requestEnd.isAfter(this.startDateTime);
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "reservationId='" + reservationId + '\'' +
                ", car=" + car +
                ", startDateTime=" + startDateTime +
                ", endDateTime=" + endDateTime +
                '}';
    }
}
