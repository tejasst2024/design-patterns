package com.tejas.design_patterns.strategy.impl_strategy;

import com.tejas.design_patterns.strategy.impl_strategy.strategy.Drive;
import com.tejas.design_patterns.strategy.impl_strategy.strategy.WheelDrive6;

public class Bus extends Vehicle {

    Bus(Drive drive) {
        super(new WheelDrive6());
    }
}
