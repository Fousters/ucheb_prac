public class SessionParticipant {
    private int idSession;
    private int idActor;
    private String participationRole;
    private String callTime;
    private String wrapTime;
    private boolean isPresent;

    public SessionParticipant(int idSession, int idActor, String participationRole,
                              String callTime, String wrapTime, boolean isPresent) {
        this.idSession = idSession;
        this.idActor = idActor;
        this.participationRole = participationRole;
        this.callTime = callTime;
        this.wrapTime = wrapTime;
        this.isPresent = isPresent;
    }

    public int getIdSession() { return idSession; }
    public int getIdActor() { return idActor; }
    public String getParticipationRole() { return participationRole; }
    public boolean isPresent() { return isPresent; }
}