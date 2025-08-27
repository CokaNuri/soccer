package nuri.soccer.api;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import nuri.soccer.domain.League;
import nuri.soccer.domain.Player;
import nuri.soccer.domain.Team;
import nuri.soccer.service.TeamService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
public class TeamApiController {

    private final TeamService teamService;

    @GetMapping("/api/team/{id}")
    public TeamDto team(@PathVariable Long id) {
        Team team = teamService.find(id);
        return new TeamDto(team);
    }

    @Data
    static class TeamDto {
        private String name;
        private League league;
        private List<TeamPlayerDto> players;
        private String coachName;

        public TeamDto(Team team) {
            name = team.getName();
            league = team.getLeague();
            List<Player> currentPlayers = team.getCurrentPlayers();
            players = currentPlayers.stream()
                    .map(p -> new TeamPlayerDto(p))
                    .collect(Collectors.toList());
            if (team.getCurrentCoach() != null) {
                coachName = team.getCurrentCoach().getName();
            } else {
                coachName = null;
            }
        }
    }

    @Data
    static class TeamPlayerDto {
        private String name;
        private int age;
        private String country;

        public TeamPlayerDto(Player player) {
            name = player.getName();
            age = player.getAge();
            country = player.getCountry();
        }
    }
}
