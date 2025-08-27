package nuri.soccer.repository;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import nuri.soccer.domain.Coach;
import nuri.soccer.domain.Player;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Repository
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CoachRepository {

    private final EntityManager em;

    @Transactional
    public Long save(Coach coach) {
        em.persist(coach);
        return coach.getId();
    }

    public Coach find(Long id) {
        return em.find(Coach.class, id);
    }

    public List<Coach> findAll() {
        return em.createQuery("select c from Coach c",Coach.class)
                .getResultList();
    }
}
