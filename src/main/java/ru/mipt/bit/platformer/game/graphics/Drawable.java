package ru.mipt.bit.platformer.game.graphics;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.utils.Disposable;

/**
 * Infrastructure rendering contract, not a framework-independent application output port.
 * Batch and Disposable belong to libGDX; a clean application boundary must not expose them.
 */
public interface Drawable extends Disposable {
    void draw(Batch batch);
}
