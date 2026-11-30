package ru.mipt.bit.platformer.game.input;


/**
 * Application input port: executes one game or UI command.
 * MoveAction and ShootAction implement game use cases; controllers submit commands through this contract.
 */
@FunctionalInterface
public interface Action {
    void execute();
}
