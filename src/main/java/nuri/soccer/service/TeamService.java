package nuri.soccer.service;

import lombok.RequiredArgsConstructor;
import nuri.soccer.domain.Coach;
import nuri.soccer.domain.Player;
import nuri.soccer.domain.Team;
import nuri.soccer.repository.TeamRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TeamService {

    private final TeamRepository teamRepository;

    @Transactional
    public Long register(Team team) {
        return teamRepository.save(team);
    }

    public Team find(Long id) {
        return teamRepository.find(id);
    }

    public List<Team> findAll() {
        return teamRepository.findAll();
    }

    public List<Player> findCurrentPlayers(Long teamId) {
        return teamRepository.findCurrentPlayers(teamId);
    }

    public Coach findCurrentCoach(Long teamId) {
        return teamRepository.findCurrentCoach(teamId);
    }



}
