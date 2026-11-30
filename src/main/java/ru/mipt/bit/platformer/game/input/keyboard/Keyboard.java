package ru.mipt.bit.platformer.game.input.keyboard;


/**
 * Input sampling port used by the keyboard adapter.
 * GdxKeyboard supplies platform input; tests supply an in-memory implementation.
 */
@FunctionalInterface
public interface Keyboard {
    boolean isKeyPressed(int keyCode);
}
