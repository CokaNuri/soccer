package nuri.soccer.controller;

import lombok.RequiredArgsConstructor;
import nuri.soccer.domain.Player;
import nuri.soccer.service.PlayerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/players")
@RequiredArgsConstructor
public class PlayerController {

    private final PlayerService playerService;

    @GetMapping
    public String listPlayers(Model model) {
        List<Player> players = playerService.findPlayers();
        model.addAttribute("players", players);
        return "player/list";
    }
}
