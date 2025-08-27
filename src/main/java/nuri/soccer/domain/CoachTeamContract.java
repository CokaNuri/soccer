package nuri.soccer.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

import static jakarta.persistence.FetchType.LAZY;

@Entity
@Getter @Setter
public class CoachTeamContract {

    @Id @GeneratedValue
    private Long id;
    private LocalDate start_date;
    private LocalDate end_date;
    private int salary;
    @Enumerated(EnumType.STRING)
    private ContractStatus status;

    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "coach_id")
    private Coach coach;

    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "team_id")
    private Team team;


    public static CoachTeamContract newContract(Coach coach, Team team) {
        CoachTeamContract contract = new CoachTeamContract();

        team.changeCoach(coach);

        contract.setCoach(coach);
        contract.setTeam(team);
        contract.setStart_date(LocalDate.now());
        contract.setStatus(ContractStatus.CURRENT);
        return contract;
    }

}
