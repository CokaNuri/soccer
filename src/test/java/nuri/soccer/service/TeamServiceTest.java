package nuri.soccer.service;

import nuri.soccer.domain.*;
import nuri.soccer.repository.CoachRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
@Transactional
@Rollback(value = false)
class TeamServiceTest {

    @Autowired TeamService teamService;
    @Autowired PlayerService playerService;
    @Autowired CoachRepository coachRepository;
    @Autowired PlayerTeamContractService playerTeamContractService;
    @Autowired CoachTeamContractService coachTeamContractService;

    @Test
    public void 팀등록() throws Exception {
        //given
        Team team = new Team();
        team.setLeague(League.LALIGA);
        team.setName("Real Madrid");

        //when
        teamService.register(team);
        Team findTeam = teamService.find(team.getId());

        //then
        Assertions.assertThat(findTeam.getId()).isEqualTo(team.getId());
        Assertions.assertThat(findTeam.getName()).isEqualTo(team.getName());
        Assertions.assertThat(findTeam.getLeague()).isEqualTo(League.LALIGA);
    }

    @Test
    public void 모든팀조회() throws Exception {
        //given
        Team team = new Team();
        team.setLeague(League.LALIGA);
        team.setName("Barcelona");


        Team team2 = new Team();
        team2.setLeague(League.EPL);
        team2.setName("Tottenham");

        //when
        teamService.register(team);
        teamService.register(team2);

        //then
        List<Team> result = teamService.findAll();
        Assertions.assertThat(result.size()).isEqualTo(2);
    }

    @Test
    public void 팀의현재선수조회() throws Exception {
        //given
        Team team = new Team();
        team.setLeague(League.EPL);
        team.setName("Manchester United");

        teamService.register(team);

        FW player = new FW();
        player.setCountry("아르헨티나");
        player.setName("메시");
        player.setFinishing(10);
        playerService.register(player);

        FW player2 = new FW();
        player2.setCountry("잉글랜드");
        player2.setName("래시포드");
        player2.setFinishing(8);
        playerService.register(player2);

        playerTeamContractService.newContract(player.getId(), team.getId(), 10000, 200000, LocalDate.of(2026, 12, 31), 7);
        playerTeamContractService.newContract(player2.getId(), team.getId(), 8000, 100000, LocalDate.of(2027, 6, 25), 9);

        //when
        Team findTeam = teamService.find(team.getId());
        List<Player> currentPlayers = teamService.findCurrentPlayers(findTeam.getId());
        //then
        Assertions.assertThat(currentPlayers.size()).isEqualTo(2);
        Assertions.assertThat(currentPlayers.get(0).getName()).isEqualTo("메시");
        Assertions.assertThat(currentPlayers.get(1).getName()).isEqualTo("래시포드");
    }

    @Test
    public void 팀의현재감독조회() throws Exception {
        //given
        Coach coach = new Coach();
        coach.setName("한지 플릭");
        coach.setCountry("독일");
        coachRepository.save(coach);

        Team team = new Team();
        team.setLeague(League.BUNDESLIGA);
        team.setName("Dortmund");
        teamService.register(team);

        coachTeamContractService.newContract(coach.getId(), team.getId(), 50000, LocalDate.of(2027, 8, 31));

        //when
        Team findTeam = teamService.find(team.getId());
        Coach findCoach = findTeam.getCurrentCoach();

        //then
        Assertions.assertThat(findCoach.getName()).isEqualTo("한지 플릭");

    }

}