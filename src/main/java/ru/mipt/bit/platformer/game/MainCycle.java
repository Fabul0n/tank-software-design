package ru.mipt.bit.platformer.game;

import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import ru.mipt.bit.platformer.game.input.CommandQueue;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.utils.Disposable;
import ru.mipt.bit.platformer.game.control.ControlStrategy;
import ru.mipt.bit.platformer.game.graphics.Drawable;

public final class MainCycle implements Disposable, FieldListener {
    private final List<ControlStrategy> controllers;
    private final Map<Obstacle, ControlStrategy> objectControllers = new LinkedHashMap<>();
    private final GameField gameField;
    private final Drawable graphics;
    private final CommandQueue commands;

    public MainCycle(List<? extends ControlStrategy> controllers, GameField gameField, Drawable graphics) {
        this(controllers, new CommandQueue(), gameField, graphics);
    }

    public MainCycle(List<? extends ControlStrategy> controllers, CommandQueue commands,
            GameField gameField, Drawable graphics) {
        this.commands = Objects.requireNonNull(commands);
        this.controllers = new ArrayList<>(Objects.requireNonNull(controllers));
        this.controllers.forEach(Objects::requireNonNull);
        this.gameField = Objects.requireNonNull(gameField);
        this.graphics = Objects.requireNonNull(graphics);
        gameField.subscribe(this);
    }

    public void control(Obstacle object, ControlStrategy controller) {
        objectControllers.put(Objects.requireNonNull(object), Objects.requireNonNull(controller));
    }

    @Override
    public void added(Obstacle object) {
    }

    @Override
    public void removed(Obstacle object) {
        objectControllers.remove(object);
    }

    public void render(float deltaTime, Batch batch) {
        for (ControlStrategy controller : controllers) {
            controller.handle(deltaTime);
        }
        for (Obstacle object : new ArrayList<>(objectControllers.keySet())) {
            ControlStrategy controller = objectControllers.get(object);
            if (controller != null) {
                controller.handle(deltaTime);
            }
        }
        commands.execute();
        gameField.update(deltaTime);
        graphics.draw(batch);
    }

    @Override
    public void dispose() {
        gameField.unsubscribe(this);
        objectControllers.clear();
        controllers.clear();
        graphics.dispose();
    }
}
