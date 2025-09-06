package com.tejas.design_patterns.factory;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class GameFactory {

    private static final List<ILevel> levels = new ArrayList<>();

    private static final Map<String, ILevel> levelILevelMap =  new HashMap<>();

    @PostConstruct
    static void initialize() {
        levels.add(new Level1Impl());
        levels.add(new Level2Impl());
        levels.forEach(l -> {
            levelILevelMap.put(l.getLevel(), l);
        });
    }

    public ILevel getLevel(String level) {
        return levelILevelMap.getOrDefault(level, new Level1Impl());
    }
}
