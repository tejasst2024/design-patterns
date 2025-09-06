package com.tejas.design_patterns.multi_step_builder;

import com.tejas.design_patterns.multi_step_builder.enums.Brand;
import com.tejas.design_patterns.multi_step_builder.enums.Model;
import com.tejas.design_patterns.multi_step_builder.enums.Platform;

import java.net.http.HttpRequest;

public class BuilderMain {

    public static void main(String[] args) {
        Car volkswoganPoloGT = Car.builder().brand(Brand.VOLKSWAGEN).platform(Platform.S1).model(new Model("GT")).build(new Car());
        System.out.println(volkswoganPoloGT);
    }
}
