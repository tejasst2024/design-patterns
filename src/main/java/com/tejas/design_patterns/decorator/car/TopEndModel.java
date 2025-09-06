package com.tejas.design_patterns.decorator.car;

import com.tejas.design_patterns.decorator.car.accessories.RoofRails;
import com.tejas.design_patterns.decorator.car.accessories.SeatCover;

public class TopEndModel extends Car {

    @Override
    public Integer cost() {
        return 2000;
    }
}
