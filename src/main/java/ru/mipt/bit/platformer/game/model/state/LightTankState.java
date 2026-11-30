package ru.mipt.bit.platformer.game.model.state;

public final class LightTankState implements TankState {
    @Override
    public float advanceMovement(float deltaTime, float secondsPerTile) {
        return deltaTime / secondsPerTile / 1f;
    }

    @Override
    public boolean canShoot() {
        return true;
    }

    @Override
    public TankState onDamage(float healthFraction) {
        return healthFraction > 0.7f ? this : new MediumTankState().onDamage(healthFraction);
    }
}
