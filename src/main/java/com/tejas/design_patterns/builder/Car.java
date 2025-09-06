package com.tejas.design_patterns.builder;

import com.tejas.design_patterns.builder.enums.Brand;
import com.tejas.design_patterns.builder.enums.Model;
import com.tejas.design_patterns.builder.enums.Platform;

public class Car {

    private Brand brand;
    private Platform platform;
    private Model model;
    private String variant;

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    public Platform getPlatform() {
        return platform;
    }

    public void setPlatform(Platform platform) {
        this.platform = platform;
    }

    public Model getModel() {
        return model;
    }

    public void setModel(Model model) {
        this.model = model;
    }

    public String getVariant() {
        return variant;
    }

    public void setVariant(String variant) {
        this.variant = variant;
    }

    public static CarBuilder builder() {
        return new CarBuilder();
    }

    @Override
    public String toString() {
        return "Car{" +
                "brand=" + brand +
                ", platform=" + platform +
                ", model=" + model +
                ", variant='" + variant + '\'' +
                '}';
    }

    public static class CarBuilder {

        private Brand brand;
        private Platform platform;
        private Model model;
        private String variant;

        CarBuilder brand(Brand brand) {
            this.brand = brand;
            return this;
        }

        CarBuilder platform(Platform platform) {
            this.platform = platform;
            return this;
        }
        CarBuilder model(Model model) {
            this.model = model;
            return this;
        }
        CarBuilder variant(String variant) {
            this.variant = variant;
            return this;
        }

        Car build() {
            Car car = new Car();
            car.setBrand(this.brand);
            car.setModel(this.model);
            car.setPlatform(this.platform);
            car.setVariant(this.variant);
            return car;
        }
    }
}
