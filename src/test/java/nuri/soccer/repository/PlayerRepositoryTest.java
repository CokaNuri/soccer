package nuri.soccer.repository;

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
class PlayerRepositoryTest {

    @Autowired PlayerRepository playerRepository;

    @Test
    @Transactional
    @Rollback(value = false)
    public void savePlayer() throws Exception {
        //given
        FW player = new FW();
        player.setName("정준영");
        player.setCountry("대한민국");
        player.setFinishing(9);
        player.setDominant_foot(Foot.RIGHT);
        //when
        Long savedId = playerRepository.save(player);
        Player findPlayer = playerRepository.find(savedId);
        //then
        Assertions.assertThat(findPlayer.getId()).isEqualTo(player.getId());
        Assertions.assertThat(findPlayer.getName()).isEqualTo("정준영");
    }
}