package nuri.soccer.service;

import lombok.RequiredArgsConstructor;
import nuri.soccer.DTO.PlayerContractDTO;
import nuri.soccer.domain.ContractStatus;
import nuri.soccer.domain.Player;
import nuri.soccer.domain.PlayerTeamContract;
import nuri.soccer.domain.Team;
import nuri.soccer.repository.PlayerRepository;
import nuri.soccer.repository.PlayerTeamContractRepository;
import nuri.soccer.repository.TeamRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PlayerTeamContractService {

    private final PlayerTeamContractRepository contractRepository;
    private final PlayerRepository playerRepository;
    private final TeamRepository teamRepository;

    @Transactional
    public Long newContract(Long playerId, Long teamId, int salary, int transferFee, LocalDate endDate, int backNumber) {
        Player player = playerRepository.find(playerId);
        Team team = teamRepository.find(teamId);
        PlayerTeamContract playerTeamContract = PlayerTeamContract.newContract(player, team);

        settingContractInfo(salary, transferFee, endDate, backNumber, playerTeamContract);

        contractRepository.save(playerTeamContract);
        return playerTeamContract.getId();
    }

    @Transactional
    public Long transfer(Long playerId, Long teamId, int salary, int transferFee, LocalDate endDate, int backNumber) {
        //선수,팀, 이전 계약 정보 조회
        Player player = playerRepository.find(playerId);
        Team team = teamRepository.find(teamId);
        PlayerTeamContract previousContract = contractRepository.findCurrent(playerId);
        //이전 계약 상태 변경, 팀의 현재 선수에서 제외
        previousContract.setEnd_date(LocalDate.now());
        previousContract.setStatus(ContractStatus.EXPIRED);
        previousContract.getTeam().getCurrentPlayers().remove(player);

        //새 계약 생성, 계약 정보 세팅
        PlayerTeamContract playerTeamContract = PlayerTeamContract.newContract(player, team);
        settingContractInfo(salary, transferFee, endDate, backNumber, playerTeamContract);

        //게약 DB에 저장
        contractRepository.save(playerTeamContract);
        return playerTeamContract.getId();
    }

    public List<PlayerTeamContract> findPlayerContracts(Long playerId) {
        return contractRepository.findPlayerContracts(playerId);
    }

    public List<PlayerContractDTO> findPlayersByTransferFee(Long teamId) {
        return contractRepository.findPlayersByTransferFee(teamId);
    }

    public PlayerTeamContract find(Long id) {
        return contractRepository.find(id);
    }

    private static void settingContractInfo(int salary, int transferFee, LocalDate endDate, int backNumber, PlayerTeamContract playerTeamContract) {
        playerTeamContract.setSalary(salary);
        playerTeamContract.setTransferFee(transferFee);
        playerTeamContract.setEnd_date(endDate);
        playerTeamContract.setBackNumber(backNumber);
    }
}
