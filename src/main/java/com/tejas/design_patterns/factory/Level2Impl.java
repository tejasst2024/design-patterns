package com.tejas.design_patterns.factory;

public class Level2Impl implements ILevel {

    @Override
    public String getLevel() {
        return Level.L2.name();
    }

    @Override
    public void start() {
        System.out.println("Loading Level 2");
    }

    @Override
    public void end() {
        System.out.println("Level 2 Complete");
    }
}
