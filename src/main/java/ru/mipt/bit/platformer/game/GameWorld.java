package ru.mipt.bit.platformer.game;

import com.badlogic.gdx.math.GridPoint2;

/**
 * Domain service port for entities interacting with their world.
 * GameField supplies the in-memory implementation inside the domain, not an external infrastructure adapter.
 * GridPoint2 currently couples this contract to libGDX.
 */
public interface GameWorld extends ObstacleDetector {
    void spawn(Obstacle object);
    void remove(Obstacle object);
    boolean hitAt(GridPoint2 tile, Obstacle projectile, Obstacle owner, int damage);
}
