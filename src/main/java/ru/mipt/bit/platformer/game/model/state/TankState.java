package ru.mipt.bit.platformer.game.model.state;

public interface TankState {
    float advanceMovement(float deltaTime, float secondsPerTile);

    boolean canShoot();

    TankState onDamage(float healthFraction);

    default float advanceReload(float deltaTime) {
        return deltaTime;
    }
}
