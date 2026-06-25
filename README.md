# Car Rental System

This project is a simple object-oriented car rental reservation system implemented in Java.

The system allows users to reserve a car of a given type at a desired start date and time for a given number of days. It supports three car types: sedan, SUV, and van. Since the number of cars of each type is limited, the system prevents overbooking when all cars of a requested type are unavailable during an overlapping time range.

## Requirements

- Reserve a car by car type.
- Support a desired start date and time.
- Support a given number of rental days.
- Support three car types: sedan, SUV, and van.
- Limit the number of cars available for each type.
- Use unit tests to verify the system behavior.

## Tech Stack

- Java 17
- Maven
- JUnit 5

## Project Structure

```text
src
├── main
│   └── java
│       └── com
│           └── zhiyao
│               └── carrental
│                   ├── exception
│                   │   └── NoCarAvailableException.java
│                   ├── model
│                   │   ├── Car.java
│                   │   ├── CarType.java
│                   │   └── Reservation.java
│                   ├── repository
│                   │   ├── CarRepository.java
│                   │   └── InMemoryCarRepository.java
│                   └── service
│                       └── ReservationService.java
└── test
    └── java
        └── com
            └── zhiyao
                └── carrental
                    └── ReservationServiceTest.java
```

## Design Overview

The system is organized around clear object-oriented responsibilities.

### Model Layer

The model layer contains the core domain objects.

- `CarType` is an enum representing the supported car types: `SEDAN`, `SUV`, and `VAN`.
- `Car` represents a physical car with a unique id and car type.
- `Reservation` represents a booking for a specific car and time range.

The `Reservation` class includes an `overlaps` method to determine whether a requested reservation time range conflicts with an existing reservation.

### Repository Layer

The repository layer manages cars and reservations.

- `CarRepository` is an interface that defines the required storage operations.
- `InMemoryCarRepository` is an in-memory implementation used for this assessment.

The current inventory is:

- 2 sedans
- 2 SUVs
- 1 van

Using a repository interface keeps the business logic decoupled from the storage implementation. In the future, the in-memory repository could be replaced with a database-backed implementation without changing the service layer.

### Service Layer

The `ReservationService` class contains the main business logic.

When a reservation request is made, the service:

1. Validates the input.
2. Calculates the requested end date and time.
3. Finds all cars of the requested type.
4. Checks each car's existing reservations for time overlap.
5. Creates and saves a reservation if a car is available.
6. Throws `NoCarAvailableException` if no car is available.

## How to Run Tests

From the project root directory, run:

```bash
mvn test
```

Expected result:

```text
BUILD SUCCESS
```

## Test Coverage

The unit tests cover the main system requirements and important edge cases:

- Successfully reserve an available sedan.
- Successfully reserve an available SUV.
- Allow multiple reservations of the same car type when enough inventory exists.
- Prevent overbooking when all cars of a type are unavailable.
- Prevent overlapping reservations for the same car.
- Prevent a new reservation from fully containing an existing reservation.
- Allow a reservation when the previous reservation ends exactly at the new start time.
- Allow a reservation when the new reservation ends exactly at an existing reservation's start time.
- Reject invalid input such as null car type, null start date, or non-positive rental days.

These tests verify that the reservation system handles both normal reservation flows and key boundary cases around limited inventory and overlapping time ranges.

## Future Improvements

Potential future improvements include:

- Add customer information.
- Add reservation cancellation.
- Add pricing calculation.
- Add reservation status.
- Add database persistence.
- Add thread-safety for concurrent reservation requests.
- Add REST API endpoints with Spring Boot.
