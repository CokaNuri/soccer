package nuri.soccer.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

import static jakarta.persistence.FetchType.*;

@Entity
@Getter @Setter
public class Team {

    @Id @GeneratedValue
    private Long id;
    private String name;
    @Enumerated(EnumType.STRING)
    private League league;
    private String image;
    @OneToOne(fetch = LAZY )
    @JoinColumn(name = "current_coach_id")
    private Coach currentCoach;

    @JsonIgnore
    @OneToMany(mappedBy = "currentTeam")
    private List<Player> currentPlayers = new ArrayList<>();

    // 연관관계 메서드
    public void changeCoach(Coach coach) {
        this.currentCoach = coach;
        coach.setCurrentTeam(this);
    }


}
