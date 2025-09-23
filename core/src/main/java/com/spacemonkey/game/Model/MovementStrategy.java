package com.spacemonkey.game.Model;

import com.badlogic.gdx.math.Vector2;

public interface MovementStrategy {
    void move(Ship ship, Vector2 direction, float delta);
}
