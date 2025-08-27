package nuri.soccer.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

import static jakarta.persistence.FetchType.*;

@Entity
@Getter
@Setter
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "position")
public class Player {

    @Id
    @GeneratedValue
    private Long id;
    private String name;
    @Enumerated(EnumType.STRING)
    private Foot dominant_foot;
    private String image;
    private int age;
    private String country;

    @ManyToOne(fetch = LAZY)
    @JoinColumn(name = "current_team_id")
    private Team currentTeam;

    @OneToMany(mappedBy = "player")
    private List<PlayerTeamContract> contracts = new ArrayList<>();

    //연관관계 메서드
    public void changePlayer(Team team) {
        this.currentTeam = team;
        team.getCurrentPlayers().add(this);
    }

}
