package com.spacemonkey.game.View;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.spacemonkey.game.Observer.GameObserver;

public class HUD implements GameObserver {
    private int currentScore = 0;
    private int currentHealth = 6;
    private boolean gameOver = false;

    private final BitmapFont font;

    public HUD(BitmapFont font) {
        this.font = font;
    }

    @Override
    public void onFruitCollected(int newScore) {
        this.currentScore = newScore;
    }

    @Override
    public void onPlayerDamaged(int currentHealth) {
        this.currentHealth = currentHealth;
    }

    @Override
    public void onPlayerDied() {
        this.gameOver = true;
    }

    public void draw(SpriteBatch batch) {
        font.setColor(Color.WHITE);
        font.draw(batch, "Fruits: " + currentScore, 20, 700);
        font.draw(batch, "Health: " + currentHealth, 20, 670);


    }
}
