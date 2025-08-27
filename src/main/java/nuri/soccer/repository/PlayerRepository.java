package nuri.soccer.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import nuri.soccer.domain.Player;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class PlayerRepository {

    private final EntityManager em;

    public Long save(Player player) {
        em.persist(player);
        return player.getId();
    }

    public Player find(Long id) {
        return em.find(Player.class, id);
    }

    public List<Player> findAll() {
        return em.createQuery("select p from Player p",Player.class)
                .getResultList();
    }
}
