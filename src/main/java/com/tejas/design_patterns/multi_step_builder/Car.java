package com.tejas.design_patterns.multi_step_builder;

import com.tejas.design_patterns.multi_step_builder.enums.Brand;
import com.tejas.design_patterns.multi_step_builder.enums.Model;
import com.tejas.design_patterns.multi_step_builder.enums.Platform;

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
        CarBuilder multiExternalCarBuilder = new ExternalCarBuilder(new InternalCarBuilder(null));
        return multiExternalCarBuilder;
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

    public abstract class CarBuilder {
        private Model model;
        private String variant;
        private Brand brand;
        private Platform platform;

        protected CarBuilder nextCarBuilder;

        CarBuilder(CarBuilder nextCarBuilder) {
            this.nextCarBuilder = nextCarBuilder;
        }

        abstract CarBuilder brand(Brand brand);

        abstract CarBuilder platform(Platform platform);

        abstract CarBuilder model(Model model);

        abstract CarBuilder variant(String variant);

        public Car build(Car car) {
            if(nextCarBuilder != null) {
                nextCarBuilder.build(car);
            }
            return car;
        }


    }

    public static class ExternalCarBuilder extends CarBuilder {

        private Brand brand;
        private Platform platform;

        ExternalCarBuilder(CarBuilder nextCarBuilder) {
            super(nextCarBuilder);
        }

        CarBuilder brand(Brand brand) {
            this.brand = brand;
            return this;
        }

        CarBuilder platform(Platform platform) {
            this.platform = platform;
            return this;
        }

        @Override
        CarBuilder model(Model model) {
            return this;
        }

        @Override
        CarBuilder variant(String variant) {
            return this;
        }

        @Override
        public Car build(Car car) {
            return car;
        }
    }

    public static class InternalCarBuilder extends CarBuilder {

        private Model model;
        private String variant;

        InternalCarBuilder(CarBuilder nextCarBuilder) {
            super(nextCarBuilder);
        }

        @Override
        CarBuilder brand(Brand brand) {
            return this;
        }

        @Override
        CarBuilder platform(Platform platform) {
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

        @Override
        public Car build(Car car) {
            return car;
        }
    }
}
