package germany.election.service;

import germany.election.exception.GlobalExceptionHandler;
import germany.election.exception.PartyNotFoundException;
import germany.election.model.ElectionResult;
import germany.election.repository.ElectionResultRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ElectionService {

    private ElectionResultRepository electionResultRepository;

    public ElectionService(ElectionResultRepository electionResultRepository) {
        this.electionResultRepository = electionResultRepository;
    }

    public List<ElectionResult> getAllList() {
        return electionResultRepository.findAll();
    }

    public ElectionResult createElectionResult(ElectionResult electionResult){
        return electionResultRepository.save(electionResult);
    }

    public ElectionResult findByParty(String partyName){

        return  electionResultRepository.findByPartyName(partyName)
                .orElseThrow(()-> new PartyNotFoundException(partyName));
    }
}
