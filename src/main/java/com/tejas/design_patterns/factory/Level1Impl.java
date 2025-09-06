package com.tejas.design_patterns.factory;

public class Level1Impl implements ILevel {
    @Override
    public String getLevel() {
        return Level.L1.name();
    }

    @Override
    public void start() {
        System.out.println("Loading Level 1");
    }

    @Override
    public void end() {
        System.out.println("Level 1 Complete");
    }
}
