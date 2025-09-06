package com.tejas.design_patterns.decorator.car.accessories;

import com.tejas.design_patterns.decorator.car.Car;

public class RoofRails extends Accessories {
    Car car;

    public RoofRails(Car car) {
        this.car = car;
    }

    @Override
    public Integer cost() {
        return car.cost() + 700;
    }
}
