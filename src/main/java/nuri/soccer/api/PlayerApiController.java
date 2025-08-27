package nuri.soccer.api;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import nuri.soccer.domain.Foot;
import nuri.soccer.domain.Player;
import nuri.soccer.domain.PlayerTeamContract;
import nuri.soccer.repository.PlayerTeamContractRepository;
import nuri.soccer.service.PlayerService;
import nuri.soccer.service.PlayerTeamContractService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

@RestController
@RequiredArgsConstructor
public class PlayerApiController {

    private final PlayerService playerService;
    private final PlayerTeamContractRepository playerTeamContractRepository;

    @GetMapping("/api/players")
    public List<PlayersDto> players() {
        List<Player> findPlayers = playerService.findPlayers();
        List<PlayersDto> collect = findPlayers.stream()
                .map(p -> new PlayersDto(p))
                .collect(Collectors.toList());
        return collect;
    }

    @GetMapping("/api/players/v1/{id}")
    public PlayerDto playerV1(@PathVariable Long id) {
        Player findPlayer = playerService.findOne(id);
        return new PlayerDto(findPlayer);
    }


    @GetMapping("/api/players/v2/{id}")
    public PlayerDetailDto playerV2(@PathVariable Long id) {
        Player findPlayer = playerService.findOne(id);
        PlayerTeamContract currentContract = playerTeamContractRepository.findCurrent(id);
        return new PlayerDetailDto(findPlayer,currentContract);
    }

    @Data
    static class PlayerDetailDto {
        private String name;
        private int age;
        private String country;
        private String team;
        private int salary;
        private int backNumber;

        public PlayerDetailDto(Player player, PlayerTeamContract contract) {
            name = player.getName();
            age = player.getAge();
            country = player.getCountry();
            team = player.getCurrentTeam().getName();
            salary = contract.getSalary();
            backNumber = contract.getBackNumber();
        }
    }
    @Data
    static class PlayerDto {
        private String name;
        private int age;
        private String country;
        private String team;
        private List<PlayerTeamContractDto> contracts;
        //private PlayerTeamContract contract;

        public PlayerDto(Player player) {
            name = player.getName();
            age = player.getAge();
            country = player.getCountry();
            team = player.getCurrentTeam().getName();

            contracts = player.getContracts().stream()
                    .map(contract -> new PlayerTeamContractDto(contract))
                    .collect(toList());
        }
    }

    @Data
    @AllArgsConstructor
    static class PlayerTeamContractDto {
        private Long contractId;
        private int salary;
        private int backNumber;

        public PlayerTeamContractDto(PlayerTeamContract contract) {
            contractId = contract.getId();
            salary = contract.getSalary();
            backNumber = contract.getBackNumber();
        }
    }

    @Data
    @AllArgsConstructor
    static class PlayersDto {
        private String name;
        private int age;
        private Foot dominantFoot;
        private String teamName;

        public PlayersDto(Player player) {
            name = player.getName();
            age = player.getAge();
            dominantFoot = player.getDominant_foot();
            teamName = player.getCurrentTeam().getName();
        }
    }


}
