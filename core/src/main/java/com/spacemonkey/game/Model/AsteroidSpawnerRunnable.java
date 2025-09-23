package com.spacemonkey.game.Model;

import com.badlogic.gdx.Gdx;
import com.spacemonkey.game.Game;

public class AsteroidSpawnerRunnable implements Runnable{
    private Game game;
    private volatile boolean running = true;

    public AsteroidSpawnerRunnable(Game game) {
        this.game = game;
    }

    @Override
    public void run() {
        while (running && !Thread.currentThread().isInterrupted()) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }


            Gdx.app.postRunnable(() -> {
                synchronized (game) {

                    if (!game.isGameOver() && game.isRunning()) {
                        game.spawnAsteroid();
                    }
                }
            });
        }
    }

    public void stop() {
        running = false;
    }
}
