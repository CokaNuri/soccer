package nuri.soccer.repository;

import nuri.soccer.domain.Coach;
import nuri.soccer.domain.FW;
import nuri.soccer.domain.Foot;
import nuri.soccer.domain.Player;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;


@SpringBootTest
class CoachRepositoryTest {

    @Autowired CoachRepository coachRepository;

    @Test
    @Transactional
    @Rollback(value = false)
    public void saveCoach() throws Exception {
        //given
        Coach coach = new Coach();
        coach.setCountry("대한민국");
        coach.setName("홍명보");

        //when
        Long savedId = coachRepository.save(coach);
        Coach findCoach = coachRepository.find(savedId);
        //then
        Assertions.assertThat(findCoach.getId()).isEqualTo(coach.getId());
        Assertions.assertThat(findCoach.getName()).isEqualTo("홍명보");
        Assertions.assertThat(findCoach.getCountry()).isEqualTo("대한민국");

    }
}