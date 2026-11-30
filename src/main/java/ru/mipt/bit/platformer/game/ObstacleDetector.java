package ru.mipt.bit.platformer.game;

import com.badlogic.gdx.math.GridPoint2;

/**
 * Narrow domain query port for checking occupied tiles.
 * GameField implements it; GridPoint2 remains a framework dependency at this boundary.
 */
@FunctionalInterface
public interface ObstacleDetector {
    boolean isTileOccupied(GridPoint2 coordinates);
}
