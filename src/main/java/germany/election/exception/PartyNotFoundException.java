package germany.election.exception;

public class PartyNotFoundException extends RuntimeException{

    public PartyNotFoundException(String partyName) {
        super("Party '" + partyName + "' does not exist in the database.");
    }
}
