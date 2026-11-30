package ru.mipt.bit.platformer.level;

import java.io.IOException;

/**
 * Application output port for obtaining a level description.
 * FileLevelSource and RandomLevelSource provide interchangeable adapters.
 */
@FunctionalInterface
public interface LevelSource {
    LevelLayout load() throws IOException;
}
