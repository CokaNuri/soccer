package nuri.soccer.service;

import lombok.RequiredArgsConstructor;
import nuri.soccer.domain.*;
import nuri.soccer.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CoachTeamContractService {

    private final CoachTeamContractRepository contractRepository;
    private final CoachRepository coachRepository;
    private final TeamRepository teamRepository;

    @Transactional
    public Long newContract(Long coachId, Long teamId, int salary, LocalDate endDate) {
        Coach coach = coachRepository.find(coachId);
        Team team = teamRepository.find(teamId);

        CoachTeamContract coachTeamContract = CoachTeamContract.newContract(coach, team);

        coachTeamContract.setSalary(salary);
        coachTeamContract.setEnd_date(endDate);
        coachTeamContract.setStatus(ContractStatus.CURRENT);
        contractRepository.save(coachTeamContract);

        return coachTeamContract.getId();
    }

    @Transactional
    public Long transfer(Long coachId, Long teamId, int salary, LocalDate endDate) {
        Coach coach = coachRepository.find(coachId);
        Team team = teamRepository.find(teamId);
        CoachTeamContract previousContract = contractRepository.findCurrent(coachId);

        previousContract.setEnd_date(LocalDate.now());
        previousContract.setStatus(ContractStatus.EXPIRED);
        previousContract.getTeam().setCurrentCoach(null);

        CoachTeamContract coachTeamContract = CoachTeamContract.newContract(coach, team);

        coachTeamContract.setSalary(salary);
        coachTeamContract.setEnd_date(endDate);
        coachTeamContract.setStatus(ContractStatus.CURRENT);
        contractRepository.save(coachTeamContract);

        return coachTeamContract.getId();
    }


    public CoachTeamContract find(Long id) {
        return contractRepository.find(id);
    }

}
