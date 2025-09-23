package com.spacemonkey.game.Observer;

public interface GameObserver {
    void onFruitCollected(int newScore);
    void onPlayerDamaged(int currentHealth);
    void onPlayerDied();
}
