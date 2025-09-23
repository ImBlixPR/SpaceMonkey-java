package com.spacemonkey.game.Model;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PlayerDaoImp implements PlayerDAO {

    private List<Player> players;
    private static final String DATA_FILE = "data.txt";
    private static final int MAX_TOP_PLAYERS = 5;


    public PlayerDaoImp() {
        players = new ArrayList<Player>();
        loadPlayersFromFile();
    }


    private void loadPlayersFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(DATA_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    try {
                        int playerId = Integer.parseInt(parts[0]);
                        float score = Float.parseFloat(parts[1]);
                        players.add(new Player(score, playerId));
                    } catch (NumberFormatException e) {
                        System.err.println("Error parsing player data: " + line);
                    }
                }
            }

            sortPlayersByScore();
        } catch (IOException e) {
            System.err.println("Could not read from file: " + e.getMessage());

        }
    }


    private void savePlayersToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DATA_FILE))) {
            for (Player player : players) {
                writer.write(player.getPlayerId() + "," + player.getScore());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Could not write to file: " + e.getMessage());
        }
    }


    private void sortPlayersByScore() {
        Collections.sort(players, new Comparator<Player>() {
            @Override
            public int compare(Player p1, Player p2) {

                return Float.compare(p2.getScore(), p1.getScore());
            }
        });
    }


    @Override
    public void deletePlayer(Player player) {

        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getPlayerId() == player.getPlayerId()) {
                players.remove(i);
                System.out.println("PlayerId " + player.getPlayerId() + ", deleted from database");
                savePlayersToFile();
                return;
            }
        }
        System.out.println("Player not found with ID: " + player.getPlayerId());
    }


    @Override
    public List<Player> getAllPlayers() {

        sortPlayersByScore();


        int numToReturn = Math.min(MAX_TOP_PLAYERS, players.size());
        return players.subList(0, numToReturn);
    }


    @Override
    public void addNewPlayer(Player player) {

        players.add(player);


        sortPlayersByScore();


        while (players.size() > MAX_TOP_PLAYERS) {
            players.remove(players.size() - 1);
        }


        savePlayersToFile();

        System.out.println("PlayerId " + player.getPlayerId() + ", added to database");
    }


    @Override
    public Player getPlayer(int playerId) {
        for (Player player : players) {
            if (player.getPlayerId() == playerId) {
                return player;
            }
        }
        return null;
    }


    @Override
    public void updatePlayer(Player player) {
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).getPlayerId() == player.getPlayerId()) {
                players.get(i).setScore(player.getScore());
                System.out.println("PlayerId " + player.getPlayerId() + ", updated in the database");


                sortPlayersByScore();


                savePlayersToFile();
                return;
            }
        }
        System.out.println("Player not found with ID: " + player.getPlayerId());
    }
}
