package ru.mipt.bit.platformer.game;

/**
 * Domain output notification port for object creation and removal.
 * GameFieldGraphics is its presentation adapter; domain code does not import graphics classes.
 */
public interface FieldListener {
    void added(Obstacle object);
    void removed(Obstacle object);
}
