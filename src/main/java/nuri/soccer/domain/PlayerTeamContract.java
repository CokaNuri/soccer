package nuri.soccer.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

import static jakarta.persistence.FetchType.*;

@Entity
@Getter @Setter
public class PlayerTeamContract {

    @Id @GeneratedValue
    private Long id;
    private LocalDate start_date;
    private LocalDate end_date;
    private int salary;
    private int transferFee;
    @Enumerated(EnumType.STRING)
    private ContractStatus status;
    private int backNumber;

    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "player_id")
    private Player player;

    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "team_id")
    private Team team;

    public static PlayerTeamContract newContract(Player player, Team team) {
        PlayerTeamContract contract = new PlayerTeamContract();

        player.changePlayer(team);

        contract.setPlayer(player);
        contract.setTeam(team);
        contract.setStart_date(LocalDate.now());
        contract.setStatus(ContractStatus.CURRENT);
        return contract;
    }

}
