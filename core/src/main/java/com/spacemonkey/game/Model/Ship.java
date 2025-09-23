package com.spacemonkey.game.Model;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector2;

public class Ship {

    public static final float MAX_SPEED = 600.0f;
    public static final float WORLD_WIDTH = 1280;
    public static final float WORLD_HEIGHT = 720;


    private Vector2 position;
    private Vector2 velocity;
    private float width = 100.0f;
    private float height = 100.0f;
    private Texture shipTexture;
    private MovementStrategy movementStrategy;


    private static final int MAX_HEALTH = 6;
    private int health = MAX_HEALTH;
    private HealthBar healthBar;
    private String ability;


    private float abiTime = 0.0f;
    public Ship() {
        this.position = new Vector2(100.0f, 100.0f);
        this.velocity = new Vector2(0.0f, 0.0f);
        shipTexture = new Texture(Gdx.files.internal("textures/monkeySpaceShip.png"));
        healthBar = new HealthBar(MAX_HEALTH, WORLD_HEIGHT);
        this.movementStrategy = new FastMovement();
        ability = "none";
    }

    public void setMovenentStrategy(MovementStrategy movementStrategy) {
        this.movementStrategy = movementStrategy;
    }

    public void setAbility(String ability) {
        this.ability = ability;
        if(ability.equalsIgnoreCase("none"))
        {
            abiTime = 0.0f;
        } else if (ability.equalsIgnoreCase("speed")) {
            abiTime = 300.0f;
        }
    }

    public String getAbility() {
        return ability;
    }

    public void applyAbility(float dt)
    {

        if(abiTime > 0.0f)
        {
            abiTime--;
        }
        else {
            ability = "none";
        }
        if (ability.equalsIgnoreCase("speed"))
        {
            setMovementStrategy(new FastMovement());
        }
        else {
            setMovementStrategy(new NormalMovement());
        }
    }

    public float getAbiTime() {
        return abiTime;
    }

    public Vector2 getPosition() {
        return position;
    }

    public void setPosition(Vector2 position) {
        this.position.set(position);
    }

    public Vector2 getVelocity() {
        return velocity;
    }

    public void setVelocity(Vector2 velocity) {
        this.velocity.set(velocity);
    }

    public float getWidth() {
        return width;
    }

    public float getHeight() {
        return height;
    }

    public float getMaxSpeed() {
        return MAX_SPEED;
    }

    public void setMovementStrategy(MovementStrategy strategy) {
        this.movementStrategy = strategy;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;

        for (int i = 0; i < MAX_HEALTH; i++) {
            healthBar.lifeCountActive[i] = (i < health);
        }
    }

    public float getRadius() {
        return width / 2.5f;
    }

    public void takeDamage() {
        health--;

        if (health >= 0) {
            healthBar.lifeCountActive[health] = false;
        }
    }

    public void reset() {
        position.set(100.0f, 100.0f);
        velocity.set(0.0f, 0.0f);
        health = MAX_HEALTH;
        ability = "none";

        for (int i = 0; i < MAX_HEALTH; i++) {
            healthBar.lifeCountActive[i] = true;
        }
    }

    public void drawShip(SpriteBatch batch) {
        batch.draw(
            shipTexture,
            position.x - width/2,
            position.y - height/2,
            width, height
        );
    }

    public void drawHealthBar(SpriteBatch batch, ShapeRenderer shapeRenderer) {
        healthBar.draw(batch, shapeRenderer, health);
    }

    public void updateMovement(Vector2 inputDirection, float delta) {

        movementStrategy.move(this, inputDirection, delta);


        clampPositionToScreen();
    }

    private void clampPositionToScreen() {

        if (position.x < -width)
            position.x = WORLD_WIDTH;
        if (position.y < -height)
            position.y = WORLD_HEIGHT;
        if (position.x > WORLD_WIDTH + width)
            position.x = -width;
        if (position.y > WORLD_HEIGHT + height)
            position.y = -height;
    }

    public void dispose() {
        shipTexture.dispose();
    }


    public class HealthBar {
        private Vector2 position;
        private float width = 200.0f;
        private float height = 100.0f;
        public boolean[] lifeCountActive;
        private int max_health;
        private Texture healthbarTexture;

        public HealthBar(int max_health, float world_height) {
            this.position = new Vector2(5, world_height - height - 5);
            this.lifeCountActive = new boolean[max_health];
            this.max_health = max_health;
            for (int i = 0; i < max_health; i++) {
                this.lifeCountActive[i] = true;
            }
            healthbarTexture = new Texture(Gdx.files.internal("textures/healthbar.png"));
        }

        public void draw(SpriteBatch batch, ShapeRenderer shapeRenderer, int playerHealth) {

            float healthWidth = (width - 40.0f) / max_health;
            float healthHeight = height - 10.0f;

            batch.end();
            shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

            for (int i = 0; i < playerHealth; i++) {
                if (lifeCountActive[i]) {
                    shapeRenderer.setColor(Color.RED);
                    shapeRenderer.rect(
                        position.x + 10.0f + (i * healthWidth) + (i * 5.0f),
                        position.y + 20.0f,
                        healthWidth,
                        healthHeight - height / 2
                    );
                }
            }

            shapeRenderer.end();
            batch.begin();


            batch.draw(
                healthbarTexture,
                position.x,
                position.y,
                width,
                height
            );
        }

        public void dispose() {
            healthbarTexture.dispose();
        }
    }
}
