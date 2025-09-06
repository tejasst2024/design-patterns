package com.tejas.design_patterns.strategy.impl_strategy;

import com.tejas.design_patterns.strategy.impl_strategy.strategy.Drive;
import com.tejas.design_patterns.strategy.impl_strategy.strategy.WheelDrive2;

public class Bike extends Vehicle {

    Bike(Drive drive) {
        super(new WheelDrive2());
    }
}
