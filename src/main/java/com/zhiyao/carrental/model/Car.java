package com.zhiyao.carrental.model;

import java.util.Objects;

public class Car {
    private final String id;
    private final CarType type;

    public Car(String id, CarType type) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("Car ID cannot be null or empty");
        }
        if (type == null) {
            throw new IllegalArgumentException("Car type cannot be null");
        }
        this.id = id;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public CarType getType() {
        return type;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Car car)) {
            return false;
        }
        return Objects.equals(id, car.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
