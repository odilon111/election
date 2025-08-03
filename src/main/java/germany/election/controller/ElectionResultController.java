package germany.election.controller;

import germany.election.model.ElectionResult;
import germany.election.service.ElectionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/election")
public class ElectionResultController {

    private ElectionService electionService;

    public ElectionResultController(ElectionService electionService){
        this.electionService = electionService;
    }

    @PostMapping
    public ElectionResult createElectionResult(@RequestBody ElectionResult electionResult){
        return electionService.createElectionResult(electionResult);
    }

    @GetMapping
    public List<ElectionResult> findAllElectionResult(){
        return electionService.getAllList();
    }

    @GetMapping("/party")
    public ElectionResult findElectionResultByParty(String party){
        return electionService.findByParty(party);

    }
}
