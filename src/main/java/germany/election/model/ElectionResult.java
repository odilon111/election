package germany.election.model;

import jakarta.annotation.Nonnull;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "election_result")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ElectionResult {
    @Id
    @Column(name = "party", nullable = false)
    private String party;
    @Column(name ="number_voters" )
    private int numberVoters;
    @Column (name = "constituency", nullable = false)
    private String constituency;
}
