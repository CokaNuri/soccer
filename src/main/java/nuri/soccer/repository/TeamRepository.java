package nuri.soccer.repository;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import nuri.soccer.domain.Coach;
import nuri.soccer.domain.Player;
import nuri.soccer.domain.Team;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class TeamRepository {

    private final EntityManager em;

    public Long save(Team team) {
        em.persist(team);
        return team.getId();
    }

    public Team find(Long id) {
        return em.find(Team.class, id);
    }


    public List<Team> findAll() {
        return em.createQuery("select t from Team t",Team.class)
                .getResultList();
    }

    public List<Player> findCurrentPlayers(Long teamId) {
        return em.createQuery("select p from Team t join t.currentPlayers p where t.id = :teamId", Player.class)
                .setParameter("teamId", teamId)
                .getResultList();
    }

    public Coach findCurrentCoach(Long coachId) {
        return  em.createQuery("select c from Team t join t.currentCoach c where t.id = :teamId", Coach.class)
                .setParameter("coachId", coachId)
                .getSingleResult();
    }

}
