package com.tejas.design_patterns.strategy.impl_strategy;

import com.tejas.design_patterns.strategy.impl_strategy.strategy.Drive;
import com.tejas.design_patterns.strategy.impl_strategy.strategy.WheelDrive4;

public class Car extends Vehicle {

    Car(Drive drive) {
        super(new WheelDrive4());
    }
}
