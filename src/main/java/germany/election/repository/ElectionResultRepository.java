package germany.election.repository;

import germany.election.model.ElectionResult;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ElectionResultRepository extends ListCrudRepository<ElectionResult, String> {
    public Optional<ElectionResult> findByPartyName(String partyName);
}
