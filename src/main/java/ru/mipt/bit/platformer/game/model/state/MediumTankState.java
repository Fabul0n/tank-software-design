package ru.mipt.bit.platformer.game.model.state;

public final class MediumTankState implements TankState {
    @Override
    public float advanceMovement(float deltaTime, float secondsPerTile) {
        return deltaTime / secondsPerTile / 2f;
    }

    @Override
    public boolean canShoot() {
        return true;
    }

    @Override
    public TankState onDamage(float healthFraction) {
        return healthFraction < 0.15f ? new HeavyTankState() : this;
    }
}
