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

@SpringBootTest
@Transactional
@Rollback(value = false)
class CoachTeamContractServiceTest {

    @Autowired CoachTeamContractService contractService;
    @Autowired
    CoachRepository coachRepository;
    @Autowired
    TeamService teamService;


    @Test
    public void 코치선수계약체결() throws Exception {
        //given
        Coach coach = new Coach();
        coach.setCountry("대한민국");
        coach.setName("홍명보");

        Team team = new Team();
        team.setName("Tottenham");
        team.setLeague(League.EPL);

        coachRepository.save(coach);
        teamService.register(team);


        //when
        Long newContract = contractService.newContract(coach.getId(), team.getId(), 10000,  LocalDate.of(2026, 12, 31));
        CoachTeamContract findContract = contractService.find(newContract);

        //then
        Assertions.assertThat(findContract.getCoach()).isEqualTo(coach);
        Assertions.assertThat(findContract.getTeam()).isEqualTo(team);
        Assertions.assertThat(findContract.getSalary()).isEqualTo(10000);

    }

    @Test
    public void 감독이적() throws Exception {
        //given
        Coach coach = new Coach();
        coach.setCountry("스페인");
        coach.setName("펩 과르디올라");

        Team team = new Team();
        team.setName("Chelsea");
        team.setLeague(League.EPL);

        coachRepository.save(coach);
        teamService.register(team);


        Long contractId = contractService.newContract(coach.getId(), team.getId(), 10000, LocalDate.of(2026, 12, 31));

        //when
        Team team2 = new Team();
        team2.setName("Barcelona");
        team2.setLeague(League.LALIGA);
        teamService.register(team2);

        Long transferId = contractService.transfer(coach.getId(), team2.getId(), 20000,  LocalDate.of(2027, 06, 16));
        CoachTeamContract newContract = contractService.find(transferId);

        //then
        Assertions.assertThat(contractService.find(contractId).getStatus()).isEqualTo(ContractStatus.EXPIRED);
        Assertions.assertThat(newContract.getTeam()).isEqualTo(team2);
        Assertions.assertThat(newContract.getCoach()).isEqualTo(coach);
    }

}