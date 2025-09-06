package com.tejas.design_patterns.builder;

import com.tejas.design_patterns.builder.enums.Brand;
import com.tejas.design_patterns.builder.enums.Model;
import com.tejas.design_patterns.builder.enums.Platform;

import java.net.http.HttpRequest;

public class BuilderMain {

    public static void main(String[] args) {
        Car volkswoganPoloGT = Car.builder().brand(Brand.VOLKSWAGEN).platform(Platform.S1).model(new Model("GT")).build();
        System.out.println(volkswoganPoloGT);
        HttpRequest httpRequest = HttpRequest.newBuilder().build();
    }
}
