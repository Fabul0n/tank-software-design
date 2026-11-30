package ru.mipt.bit.platformer.game.model.state;

public final class HeavyTankState implements TankState {
    @Override
    public float advanceMovement(float deltaTime, float secondsPerTile) {
        return deltaTime / secondsPerTile / 3f;
    }

    @Override
    public boolean canShoot() {
        return false;
    }

    @Override
    public TankState onDamage(float healthFraction) {
        return this;
    }
}
