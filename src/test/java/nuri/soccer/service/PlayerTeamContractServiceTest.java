package nuri.soccer.service;

import jakarta.persistence.EntityManager;
import nuri.soccer.DTO.PlayerContractDTO;
import nuri.soccer.domain.*;
import nuri.soccer.repository.PlayerRepository;
import nuri.soccer.repository.TeamRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
@Rollback(value = false)
class PlayerTeamContractServiceTest {

    @Autowired PlayerTeamContractService contractService;
    @Autowired
    PlayerService playerService;
    @Autowired
    TeamService teamService;


    @Test
    public void 팀선수계약체결() throws Exception {
        //given
        FW player = new FW();
        player.setCountry("대한민국");
        player.setName("손흥민");
        player.setFinishing(9);
        player.setAge(33);
        player.setDominant_foot(Foot.RIGHT);
        Team team = new Team();
        team.setName("Tottenham");
        team.setLeague(League.EPL);

        playerService.register(player);
        teamService.register(team);


        //when
        Long newContract = contractService.newContract(player.getId(), team.getId(), 10000, 20000, LocalDate.of(2026, 12, 31), 7);
        PlayerTeamContract findContract = contractService.find(newContract);

        //then
        Assertions.assertThat(findContract.getPlayer()).isEqualTo(player);
        Assertions.assertThat(findContract.getTeam()).isEqualTo(team);
        Assertions.assertThat(findContract.getBackNumber()).isEqualTo(7);

    }

    @Test
    public void 선수이적() throws Exception {
        //given
        FW player = new FW();
        player.setCountry("벨기에");
        player.setName("아자르");
        player.setFinishing(10);
        player.setAge(33);
        player.setDominant_foot(Foot.RIGHT);
        Team team = new Team();
        team.setName("Chelsea");
        team.setLeague(League.EPL);

        playerService.register(player);
        teamService.register(team);

        Long contractId = contractService.newContract(player.getId(), team.getId(), 10000, 20000, LocalDate.of(2026, 12, 31), 7);

        //when
        Team team2 = new Team();
        team2.setName("Barcelona");
        team2.setLeague(League.LALIGA);
        teamService.register(team2);

        Long transferId = contractService.transfer(player.getId(), team2.getId(), 20000, 40000, LocalDate.of(2027, 6, 16), 10);
        PlayerTeamContract newContract = contractService.find(transferId);

        //then
        Assertions.assertThat(contractService.find(contractId).getStatus()).isEqualTo(ContractStatus.EXPIRED);
        Assertions.assertThat(newContract.getTeam()).isEqualTo(team2);
        Assertions.assertThat(newContract.getPlayer()).isEqualTo(player);
    }

    @Test
    public void 선수의계약이력조회() throws Exception {
        //given
        MF player = new MF();
        player.setName("페드리");
        player.setCountry("스페인");
        player.setDominant_foot(Foot.RIGHT);
        player.setPassing(10);
        player.setAge(23);
        playerService.register(player);

        Team team = new Team();
        team.setName("Napoli");
        team.setLeague(League.SERIA);

        Team team2 = new Team();
        team2.setName("Arsenal");
        team2.setLeague(League.EPL);

        teamService.register(team);
        teamService.register(team2);


        //when
        contractService.newContract(player.getId(), team.getId(), 10000, 50000, LocalDate.of(2025, 6, 16), 8);
        contractService.transfer(player.getId(), team2.getId(), 10000, 50000, LocalDate.of(2027, 12, 31), 11);

        //then
        List<PlayerTeamContract> playerContracts = contractService.findPlayerContracts(player.getId());
        Assertions.assertThat(playerContracts.size()).isEqualTo(2);
        Assertions.assertThat(playerContracts.get(0).getTeam().getName()).isEqualTo("Napoli");
        Assertions.assertThat(playerContracts.get(0).getStatus()).isEqualTo(ContractStatus.EXPIRED);
        Assertions.assertThat(playerContracts.get(1).getTeam().getName()).isEqualTo("Arsenal");
        Assertions.assertThat(playerContracts.get(1).getStatus()).isEqualTo(ContractStatus.CURRENT);
    }

    @Test
    public void 팀별선수이적료기준정렬조회() throws Exception {
        //given
        FW player = new FW();
        player.setCountry("아르헨티나");
        player.setName("메시");
        player.setDominant_foot(Foot.LEFT);
        player.setFinishing(10);
        player.setAge(37);

        MF player2 = new MF();
        player2.setName("로드리");
        player2.setCountry("스페인");
        player2.setDominant_foot(Foot.RIGHT);
        player2.setPassing(10);
        player2.setAge(30);

        DF player3 = new DF();
        player3.setName("김민재");
        player3.setCountry("대한민국");
        player3.setDominant_foot(Foot.RIGHT);
        player3.setClearance(9);
        player3.setAge(29);

        Team team = new Team();
        team.setName("Barcelona");
        team.setLeague(League.LALIGA);

        playerService.register(player);
        playerService.register(player2);
        playerService.register(player3);
        teamService.register(team);

        //when
        contractService.newContract(player.getId(), team.getId(), 30000, 70000, LocalDate.of(2025, 6, 16), 10);
        contractService.newContract(player2.getId(), team.getId(), 20000, 100000, LocalDate.of(2025, 12, 31), 8);
        contractService.newContract(player3.getId(), team.getId(), 10000, 200000, LocalDate.of(2026, 9, 29), 4);
        //then

        List<PlayerContractDTO> DTO = contractService.findPlayersByTransferFee(team.getId());
        Assertions.assertThat(DTO.size()).isEqualTo(3);
        Assertions.assertThat(DTO.getFirst().getName()).isEqualTo("김민재");
        Assertions.assertThat(DTO.getFirst().getTransferFee()).isEqualTo(200000);
        Assertions.assertThat(DTO.getLast().getName()).isEqualTo("메시");
        Assertions.assertThat(DTO.getLast().getTransferFee()).isEqualTo(70000);
    }
}