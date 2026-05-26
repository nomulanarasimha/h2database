
package com.example.player.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
import com.example.player.repository.PlayerRepository;
import com.example.player.model.PlayerRowMapper;
import com.example.player.model.Player;

@Service
public class PlayerH2Service implements PlayerRepository {
  @Autowired
  private JdbcTemplate db;

  @Override
  public ArrayList<Player> getPlayers() {
    List<Player> aa = db.query("select*from TEAM", new PlayerRowMapper());
    ArrayList<Player> arr = new ArrayList<>(aa);
    return arr;
  }

  @Override

  public Player getPlayer(int id)

  {
    try {
      Player p = db.queryForObject("select * from TEAM where playerId=?", new PlayerRowMapper(), id);
      return p;
    } catch (Exception e) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }

  }

  @Override
  public Player addPlayer(Player pp) {
    db.update("Insert into  TEAM(playerName,jerseyNumber,role) values(?,?,?)", pp.getPlayerName(), pp.getJerseyNumber(),
        pp.getRole());
    return db.queryForObject("select * from TEAM where playerName=? and jerseyNumber=? and role=?",
        new PlayerRowMapper(), pp.getPlayerName(), pp.getJerseyNumber(), pp.getRole());

  }

  @Override
  public Player updatePlayer(Player pp, int id) {
    if (pp.getPlayerName() != null) {
      db.update("update TEAM set playerName=? where playerId=?", pp.getPlayerName(), id);
    }
    if (pp.getJerseyNumber() != 0) {
      db.update("update TEAM set jerseyNumber=? where playerId=?", pp.getJerseyNumber(), id);
    }
    if (pp.getRole() != null) {
      db.update("update TEAM  set role=? where playerId=?", pp.getRole(), id);
    }
    return getPlayer(id);
  }

  @Override
  public void deletePlayer(int id) {
    db.update("delete from TEAM where playerId=? ", id);
  }
}
