package nuri.soccer.repository;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import nuri.soccer.domain.CoachTeamContract;
import nuri.soccer.domain.PlayerTeamContract;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class CoachTeamContractRepository {

    private final EntityManager em;

    public Long save(CoachTeamContract contract) {
        em.persist(contract);
        return contract.getId();
    }

    public CoachTeamContract find(Long id) {
        return em.find(CoachTeamContract.class, id);
    }

    public List<CoachTeamContract> findAll() {
        return em.createQuery("select c from CoachTeamContract",CoachTeamContract.class)
                .getResultList();
    }

    public CoachTeamContract findCurrent(Long coachId) {
        return em.createQuery("select c from CoachTeamContract c where c.status = CURRENT and c.coach.id = :coachId",CoachTeamContract.class)
                .setParameter("coachId",coachId)
                .getSingleResult();
    }

}
