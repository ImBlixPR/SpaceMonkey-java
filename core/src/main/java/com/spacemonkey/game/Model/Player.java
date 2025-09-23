package com.spacemonkey.game.Model;

public class Player {

    private float score;
    private int playerId;


    public Player(float score, int playerId)
    {

        this.score = score;
        this.playerId = playerId;
    }


    public float getScore() { return score; }


    public void setScore(float score) { this.score = score; }


    public int getPlayerId() { return playerId; }


    public void setPlayerId(int playerId)
    {
        this.playerId = playerId;
    }
}
