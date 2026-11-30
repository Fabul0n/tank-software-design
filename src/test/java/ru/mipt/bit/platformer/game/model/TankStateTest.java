package ru.mipt.bit.platformer.game.model;

import java.util.ArrayList;
import java.util.List;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Interpolation;
import org.junit.jupiter.api.Test;
import ru.mipt.bit.platformer.game.Direction;
import ru.mipt.bit.platformer.game.FieldListener;
import ru.mipt.bit.platformer.game.GameField;
import ru.mipt.bit.platformer.game.Obstacle;
import static org.junit.jupiter.api.Assertions.*;

class TankStateTest {
    @Test
    void speedChangesAtExactHealthBoundaries() {
        int[] remaining = {100, 71, 70, 15, 14, 1};
        float[] divisors = {1f, 1f, 2f, 2f, 3f, 3f};
        for (int i = 0; i < remaining.length; i++) {
            Tank tank = tank(new GameField(10, 10), 100);
            if (remaining[i] < 100) {
                tank.hit(100 - remaining[i]);
            }
            assertTrue(tank.move(Direction.RIGHT));
            tank.update(0.4f);
            assertEquals(1f + 1f / divisors[i], positionX(tank), 0.00001f,
                    "Remaining health: " + remaining[i]);
        }
    }

    @Test
    void shootingIsAllowedAtFifteenPercentAndBlockedBelowIt() {
        for (int remaining : new int[] {100, 71, 70, 15, 14, 1}) {
            GameField field = new GameField(10, 10);
            Tank tank = tank(field, 100);
            List<Obstacle> objects = observe(field);
            if (remaining < 100) {
                tank.hit(100 - remaining);
            }
            tank.shoot();
            assertEquals(remaining >= 15 ? 2 : 1, objects.size(),
                    "Remaining health: " + remaining);
        }
    }

    @Test
    void damageChangesRemainingMovementWithoutResettingProgress() {
        GameField field = new GameField(10, 10);
        Tank tank = tank(field, 100);
        tank.move(Direction.RIGHT);
        tank.update(0.2f);
        assertEquals(1.5f, positionX(tank));
        tank.hit(30);
        assertEquals(1.5f, positionX(tank));
        tank.update(0.2f);
        assertEquals(1.75f, positionX(tank));
        tank.hit(56);
        assertEquals(1.75f, positionX(tank));
        assertTrue(tank.occupies(new GridPoint2(1, 1)));
        assertTrue(tank.occupies(new GridPoint2(2, 1)));
        tank.update(0.3f);
        assertEquals(2f, positionX(tank));
        assertFalse(tank.isMoving());
        assertFalse(tank.occupies(new GridPoint2(1, 1)));
    }

    @Test
    void thresholdsUseInitialHealthInsteadOfOneHundred() {
        Tank tank = tank(new GameField(10, 10), 80);
        tank.hit(24);
        tank.move(Direction.RIGHT);
        tank.update(0.4f);
        assertEquals(1.5f, positionX(tank));
        tank.hit(44);
        tank.update(0.2f);
        assertEquals(1.75f, positionX(tank));
        tank.hit(1);
        tank.update(0.15f);
        assertEquals(1.875f, positionX(tank));
    }

    @Test
    void repeatedDamageWithinStateDoesNotStackSlowdown() {
        Tank tank = tank(new GameField(10, 10), 100);
        tank.hit(30);
        tank.hit(10);
        tank.hit(10);
        tank.move(Direction.RIGHT);
        tank.update(0.4f);
        assertEquals(1.5f, positionX(tank));
    }

    @Test
    void mediumStateKeepsReloadTimeAndHeavyStateCannotFireAfterReload() {
        GameField field = new GameField(30, 10);
        Tank tank = tank(field, 100);
        tank.hit(30);
        List<Obstacle> objects = observe(field);
        tank.shoot();
        field.update(0.75f);
        tank.shoot();
        assertEquals(2, objects.size());
        field.update(0.25f);
        tank.shoot();
        assertEquals(3, objects.size());
        tank.hit(56);
        tank.update(2f);
        tank.shoot();
        assertEquals(3, objects.size());
    }

    @Test
    void fatalDamageStillRemovesTankFromAnyState() {
        for (int damage : new int[] {0, 30, 86}) {
            GameField field = new GameField(10, 10);
            Tank tank = tank(field, 100);
            List<Obstacle> objects = observe(field);
            if (damage > 0) {
                tank.hit(damage);
            }
            tank.hit(100);
            tank.shoot();
            assertTrue(objects.isEmpty());
            assertFalse(tank.move(Direction.RIGHT));
        }
    }

    private float positionX(Tank tank) {
        return tank.movementSnapshot().interpolatePosition(Interpolation.linear).x;
    }

    private Tank tank(GameField field, int health) {
        Tank tank = new Tank(new GridPoint2(1, 1), field, 0.4f, health, 50, 0.2f, 1f);
        field.spawn(tank);
        return tank;
    }

    private List<Obstacle> observe(GameField field) {
        List<Obstacle> objects = new ArrayList<>();
        field.subscribe(new FieldListener() {
            @Override
            public void added(Obstacle object) { objects.add(object); }

            @Override
            public void removed(Obstacle object) { objects.remove(object); }
        });
        return objects;
    }
}
