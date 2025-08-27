package nuri.soccer.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class Coach {

    @Id @GeneratedValue
    private Long id;

    private String name;
    private String image;
    private String country;
    @OneToOne(mappedBy = "currentCoach")
    private Team currentTeam;
}
