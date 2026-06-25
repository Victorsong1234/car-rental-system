package com.zhiyao.carrental;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.zhiyao.carrental.exception.NoCarAvailableException;
import com.zhiyao.carrental.model.CarType;
import com.zhiyao.carrental.model.Reservation;
import com.zhiyao.carrental.repository.CarRepository;
import com.zhiyao.carrental.repository.InMemoryCarRepository;
import com.zhiyao.carrental.service.ReservationService;

public class ReservationServiceTest {
    private ReservationService reservationService;

    @BeforeEach
    void setUp() {
        CarRepository carRepository = new InMemoryCarRepository();
        reservationService = new ReservationService(carRepository);
    }

    @Test
    void shouldReserveSedanSuccessfullyWhenAvailable() {
        LocalDateTime start = LocalDateTime.of(2026, 6, 25, 10, 0);

        Reservation reservation = reservationService.reserveCar(CarType.SEDAN, start, 3);

        assertNotNull(reservation);
        assertEquals(CarType.SEDAN, reservation.getCar().getType());
        assertEquals(start, reservation.getStartDateTime());
        assertEquals(start.plusDays(3), reservation.getEndDateTime());
    }

    @Test
    void shouldAllowSameCarTypeWhenEnoughCarsAvailable() {
        LocalDateTime start = LocalDateTime.of(2026, 6, 25, 10, 0, 0);

        Reservation reservation1 = reservationService.reserveCar(CarType.SEDAN, start, 3);
        Reservation reservation2 = reservationService.reserveCar(CarType.SEDAN, start, 3);

        assertNotNull(reservation1);
        assertNotNull(reservation2);
        assertNotEquals(reservation1.getCar().getId(), reservation2.getCar().getId());
    }

    @Test
    void shouldThrowExceptionWhenNoCarsAvailableForOverlappingTime() {
        LocalDateTime start = LocalDateTime.of(2026, 6, 25, 10, 0);

        reservationService.reserveCar(CarType.SEDAN, start, 3);
        reservationService.reserveCar(CarType.SEDAN, start, 3);

        assertThrows(NoCarAvailableException.class, () -> {
            reservationService.reserveCar(CarType.SEDAN, start, 3);
        });
    }

    @Test
    void shouldThrowExceptionWhenVanIsAlreadyReservedForOverlappingTime() {
        LocalDateTime firstStart = LocalDateTime.of(2026, 6, 25, 10, 0);
        LocalDateTime secondStart = LocalDateTime.of(2026, 6, 26, 10, 0);

        reservationService.reserveCar(CarType.VAN, firstStart, 3);

        assertThrows(NoCarAvailableException.class, () -> {
            reservationService.reserveCar(CarType.VAN, secondStart, 2);
        });
    }

    @Test
    void shouldAllowReservationAfterPreviousReservationEnds() {
        LocalDateTime firstStart = LocalDateTime.of(2026, 6, 25, 10, 0);
        LocalDateTime secondStart = LocalDateTime.of(2026, 6, 28, 10, 0);

        Reservation first = reservationService.reserveCar(CarType.VAN, firstStart, 3);
        Reservation second = reservationService.reserveCar(CarType.VAN, secondStart, 2);

        assertNotNull(first);
        assertNotNull(second);
        assertEquals(first.getCar().getId(), second.getCar().getId());
    }

    @Test
    void shouldThrowExceptionForInvalidNumberOfDays() {
        LocalDateTime start = LocalDateTime.of(2026, 6, 25, 10, 0);

        assertThrows(IllegalArgumentException.class, () -> {
            reservationService.reserveCar(CarType.SUV, start, 0);
        });
    }

    @Test
    void shouldThrowExceptionForNullCarType() {
        LocalDateTime start = LocalDateTime.of(2026, 6, 25, 10, 0);

        assertThrows(IllegalArgumentException.class, () -> {
            reservationService.reserveCar(null, start, 3);
        });
    }

    @Test
    void shouldThrowExceptionForNullStartDateTime() {
        assertThrows(IllegalArgumentException.class, () -> {
            reservationService.reserveCar(CarType.SUV, null, 3);
        });
    }

    @Test
    void shouldReserveSuvSuccessfullyWhenAvailable() {
        LocalDateTime start = LocalDateTime.of(2026, 6, 25, 10, 0);

        Reservation reservation = reservationService.reserveCar(CarType.SUV, start, 2);

        assertNotNull(reservation);
        assertEquals(CarType.SUV, reservation.getCar().getType());
        assertEquals(start, reservation.getStartDateTime());
        assertEquals(start.plusDays(2), reservation.getEndDateTime());
    }

    @Test
    void shouldThrowExceptionWhenNewReservationFullyContainsExistingReservation() {
        LocalDateTime existingStart = LocalDateTime.of(2026, 6, 26, 10, 0);
        LocalDateTime newStart = LocalDateTime.of(2026, 6, 25, 10, 0);

        reservationService.reserveCar(CarType.VAN, existingStart, 2);

        assertThrows(NoCarAvailableException.class, () -> {
            reservationService.reserveCar(CarType.VAN, newStart, 5);
        });
    }

    @Test
    void shouldAllowReservationWhenNewReservationEndsAtExistingStartTime() {
        LocalDateTime existingStart = LocalDateTime.of(2026, 6, 28, 10, 0);
        LocalDateTime newStart = LocalDateTime.of(2026, 6, 26, 10, 0);

        Reservation existing = reservationService.reserveCar(CarType.VAN, existingStart, 2);
        Reservation newReservation = reservationService.reserveCar(CarType.VAN, newStart, 2);

        assertNotNull(existing);
        assertNotNull(newReservation);
        assertEquals(existing.getCar().getId(), newReservation.getCar().getId());
    }
}
