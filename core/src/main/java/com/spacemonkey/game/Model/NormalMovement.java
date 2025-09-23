package com.spacemonkey.game.Model;

import com.badlogic.gdx.math.Vector2;

public class NormalMovement implements MovementStrategy {
    private static final float ACCELERATION = 800.0f;
    private static final float DECELERATION = 400.0f;

    @Override
    public void move(Ship ship, Vector2 direction, float delta) {
        if (direction.len() > 0.0f) {
            direction.nor();
            ship.getVelocity().add(
                direction.x * ACCELERATION * delta,
                direction.y * ACCELERATION * delta
            );

            if (ship.getVelocity().len() > Ship.MAX_SPEED) {
                ship.getVelocity().nor().scl(Ship.MAX_SPEED);
            }
        } else {

            if (ship.getVelocity().len() > 0.0f) {
                Vector2 deceleration = new Vector2(ship.getVelocity()).nor().scl(DECELERATION * delta);


                if (deceleration.len() > ship.getVelocity().len()) {
                    ship.getVelocity().set(0, 0);
                } else {
                    ship.getVelocity().sub(deceleration);
                }
            }
        }


        ship.setPosition(ship.getPosition().cpy().add(
            ship.getVelocity().x * delta,
            ship.getVelocity().y * delta
        ));
    }
}
