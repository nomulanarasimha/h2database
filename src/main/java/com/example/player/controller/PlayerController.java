
package com.example.player.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.player.service.PlayerH2Service;
import com.example.player.model.Player;

@RestController
public class PlayerController {
    @Autowired
    public PlayerH2Service servicee;

    @GetMapping("/players")
    public ArrayList<Player> getPlayers() {
        return servicee.getPlayers();

    }

    @GetMapping("/players/{id}")
    public Player getPlayer(@PathVariable("id") int id) {
        return servicee.getPlayer(id);
    }

    @PostMapping("/players")
    public Player addPlayer(@RequestBody Player pp) {
        return servicee.addPlayer(pp);
    }

    @PutMapping("/players/{id}")
    public Player updatePlayer(@RequestBody Player pp, @PathVariable("id") int id) {
        return servicee.updatePlayer(pp, id);
    }

    @DeleteMapping("/players/{id}")
    public void deletePlayer(@PathVariable("id") int id) {
        servicee.deletePlayer(id);
    }

}
