package com.tejas.design_patterns.factory;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.Arrays;
import java.util.List;

public class GameMain {

    public static void main(String[] args) {
        GameFactory gameFactory = new GameFactory();
        GameFactory.initialize();
        List<String> levels = Arrays.asList("L1", "L2");
        System.out.println("Starting Game");
        levels.forEach(s -> {
            ILevel level = gameFactory.getLevel(s);
            level.start();
            level.end();
        });
        System.out.println("Game Over");
    }
}
