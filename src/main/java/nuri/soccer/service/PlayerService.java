package nuri.soccer.service;

import lombok.RequiredArgsConstructor;
import nuri.soccer.domain.Player;
import nuri.soccer.repository.PlayerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class PlayerService {

    private final PlayerRepository playerRepository;

    @Transactional
    public Long register(Player player) {
        return playerRepository.save(player);
    }

    public Player findOne(Long id) {
        return playerRepository.find(id);
    }

    public List<Player> findPlayers() {
        return playerRepository.findAll();
    }

}
