package com.tejas.design_patterns.strategy.impl_strategy;

import com.tejas.design_patterns.strategy.impl_strategy.strategy.Drive;

public class Vehicle {

    Drive obj;

    Vehicle(Drive obj) {
        this.obj = obj;
    }

    public void drive() {
        obj.drive();
    }

}
