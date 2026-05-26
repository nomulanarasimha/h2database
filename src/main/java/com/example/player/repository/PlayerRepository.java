package com.example.player.repository;

import com.example.player.model.Player;
import java.util.*;

public interface PlayerRepository {
    ArrayList<Player> getPlayers();

    Player getPlayer(int id);

    Player addPlayer(Player pp);

    Player updatePlayer(Player pp, int id);

    void deletePlayer(int id);

}