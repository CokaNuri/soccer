package nuri.soccer.repository;

import nuri.soccer.domain.League;
import nuri.soccer.domain.Team;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
@Rollback(value = false)
class TeamRepositoryTest {

    @Autowired TeamRepository teamRepository;

    @Test
    public void saveTeam() throws Exception {
        //given
        Team team = new Team();
        team.setName("Manchester United");
        team.setLeague(League.EPL);
        //when
        teamRepository.save(team);
        Team findTeam = teamRepository.find(team.getId());

        //then
        Assertions.assertThat(findTeam.getName()).isEqualTo(team.getName());
        Assertions.assertThat(findTeam.getId()).isEqualTo(team.getId());
    }

    @Test
    public void 전체팀조회() throws Exception {
        //given
        Team team = new Team();
        team.setName("Manchester United");
        team.setLeague(League.EPL);
        Team team2 = new Team();
        team2.setName("Barcelona");
        team2.setLeague(League.LALIGA);

        teamRepository.save(team);
        teamRepository.save(team2);
        //when
        List<Team> teams = teamRepository.findAll();
        //then
        Assertions.assertThat(teams.size()).isEqualTo(2);
    }
}