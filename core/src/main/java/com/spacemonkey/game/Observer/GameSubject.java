package com.spacemonkey.game.Observer;

import java.util.ArrayList;
import java.util.List;

public abstract class GameSubject {
    private final List<GameObserver> observers = new ArrayList<>();

    public void addObserver(GameObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(GameObserver observer) {
        observers.remove(observer);
    }

    protected void notifyFruitCollected(int newScore) {
        for (GameObserver obs : observers) {
            obs.onFruitCollected(newScore);
        }
    }

    protected void notifyPlayerDamaged(int currentHealth) {
        for (GameObserver obs : observers) {
            obs.onPlayerDamaged(currentHealth);
        }
    }

    protected void notifyPlayerDied() {
        for (GameObserver obs : observers) {
            obs.onPlayerDied();
        }
    }
}
