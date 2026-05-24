package com.spacemonkey.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.spacemonkey.game.Observer.GameObserver;

public class SoundManager implements GameObserver {
    private Sound collectSound;
    private Sound damageSound;
    private Sound deathSound;
    private Sound dashSound;
    private Sound victorySound;
    private Sound menuClickSound;
    private Music bgMusic;

    private boolean soundsEnabled = true;

    public SoundManager() {
        try {
            collectSound = Gdx.audio.newSound(Gdx.files.internal("sounds/collect.wav"));
            damageSound = Gdx.audio.newSound(Gdx.files.internal("sounds/damage.wav"));
            deathSound = Gdx.audio.newSound(Gdx.files.internal("sounds/death.wav"));
            dashSound = Gdx.audio.newSound(Gdx.files.internal("sounds/dash.wav"));
            victorySound = Gdx.audio.newSound(Gdx.files.internal("sounds/victory.wav"));
            menuClickSound = Gdx.audio.newSound(Gdx.files.internal("sounds/menu_click.wav"));
            bgMusic = Gdx.audio.newMusic(Gdx.files.internal("sounds/bgmusic.wav"));

            bgMusic.setLooping(true);
            bgMusic.setVolume(0.3f);
        } catch (Exception e) {
            Gdx.app.log("SoundManager", "Failed to load sounds: " + e.getMessage());
            soundsEnabled = false;
        }
    }

    public void startBGMusic() {
        if (bgMusic != null && !bgMusic.isPlaying()) {
            bgMusic.play();
        }
    }

    public void stopBGMusic() {
        if (bgMusic != null && bgMusic.isPlaying()) {
            bgMusic.stop();
        }
    }

    public void playMenuClick() {
        playSound(menuClickSound, 0.5f);
    }

    public void playDash() {
        playSound(dashSound, 0.4f);
    }

    public void setSoundsEnabled(boolean enabled) {
        this.soundsEnabled = enabled;
    }

    private void playSound(Sound sound, float volume) {
        if (sound != null && soundsEnabled) {
            sound.play(volume);
        }
    }

    @Override
    public void onFruitCollected(int newScore) {
        playSound(collectSound, 0.5f);
    }

    @Override
    public void onPlayerDamaged(int currentHealth) {
        playSound(damageSound, 0.6f);
    }

    @Override
    public void onPlayerDied() {
        playSound(deathSound, 0.7f);
        stopBGMusic();
    }

    public void playVictory() {
        playSound(victorySound, 0.6f);
        stopBGMusic();
    }

    public void dispose() {
        if (collectSound != null) collectSound.dispose();
        if (damageSound != null) damageSound.dispose();
        if (deathSound != null) deathSound.dispose();
        if (dashSound != null) dashSound.dispose();
        if (victorySound != null) victorySound.dispose();
        if (menuClickSound != null) menuClickSound.dispose();
        if (bgMusic != null) bgMusic.dispose();
    }
}
