package com.tejas.design_patterns.decorator.car.accessories;

import com.tejas.design_patterns.decorator.car.Car;
import com.tejas.design_patterns.decorator.car.MidVariantModel;

public class SeatCover extends Accessories {

    Car car;

    public SeatCover(Car car) {
        this.car = car;
    }

    @Override
    public Integer cost() {
        return this.car.cost() + 500;
    }
}
