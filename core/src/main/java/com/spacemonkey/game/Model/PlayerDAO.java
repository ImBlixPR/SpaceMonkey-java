package com.spacemonkey.game.Model;

import java.util.List;

public interface PlayerDAO {
    List<Player> getAllPlayers();
    void addNewPlayer(Player player);
    Player getPlayer(int playerId);
    void updatePlayer(Player player);
    void deletePlayer(Player player);
}
