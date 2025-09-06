package com.tejas.design_patterns.decorator.car;

import com.tejas.design_patterns.decorator.car.accessories.RoofRails;
import com.tejas.design_patterns.decorator.car.accessories.SeatCover;

public class CarDecoratorMain {

    public static void main(String[] args) {
        Car car = new SeatCover(new MidVariantModel());
        System.out.println(car.cost());
        car = new SeatCover(new RoofRails(new MidVariantModel()));
        System.out.println(car.cost());
        car = new TopEndModel();
        car = new SeatCover(car);
        car = new RoofRails(car);
        System.out.println(car.cost());
    }
}
