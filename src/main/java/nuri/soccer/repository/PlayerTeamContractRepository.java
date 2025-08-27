package nuri.soccer.repository;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import nuri.soccer.DTO.PlayerContractDTO;
import nuri.soccer.domain.PlayerTeamContract;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class PlayerTeamContractRepository {

    private final EntityManager em;

    public Long save(PlayerTeamContract contract) {
        em.persist(contract);
        return contract.getId();
    }

    public PlayerTeamContract find(Long id) {
        return em.find(PlayerTeamContract.class, id);
    }

    public List<PlayerTeamContract> findAll() {
        return em.createQuery("select c from PlayerTeamContract",PlayerTeamContract.class)
                .getResultList();
    }

    public PlayerTeamContract findCurrent(Long playerId) {
        return em.createQuery("select c from PlayerTeamContract c where c.status = CURRENT and c.player.id = :playerId",PlayerTeamContract.class)
                .setParameter("playerId",playerId)
                .getSingleResult();
    }

    public  List<PlayerTeamContract> findPlayerContracts(Long playerId) {
        return em.createQuery("select c from PlayerTeamContract c where c.player.id = :playerId", PlayerTeamContract.class)
                .setParameter("playerId", playerId)
                .getResultList();
    }

    public List<PlayerContractDTO> findPlayersByTransferFee(Long teamId) {
        return em.createQuery("select new nuri.soccer.DTO.PlayerContractDTO(c.player.name,c.transferFee) from PlayerTeamContract c where c.team.id = :teamId " +
                        "order by c.transferFee desc", PlayerContractDTO.class)                .setParameter("teamId", teamId)
                .getResultList();
    }

}
