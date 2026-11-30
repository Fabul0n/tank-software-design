package ru.mipt.bit.platformer.game.input.keyboard;

import com.badlogic.gdx.Gdx;

/**
 * Infrastructure adapter for Keyboard: reads libGDX keyboard state.
 */
public class GdxKeyboard implements Keyboard {
    @Override
    public boolean isKeyPressed(int keyCode) {
        return Gdx.input.isKeyPressed(keyCode);
    }
}
