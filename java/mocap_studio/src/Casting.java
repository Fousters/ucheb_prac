public class Casting {
    private int idActor;
    private int idProject;
    private boolean isApproved;
    private String castingDate;

    public Casting(int idActor, int idProject, boolean isApproved, String castingDate) {
        this.idActor = idActor;
        this.idProject = idProject;
        this.isApproved = isApproved;
        this.castingDate = castingDate;
    }

    public int getIdActor() { return idActor; }
    public int getIdProject() { return idProject; }
    public boolean isApproved() { return isApproved; }
    public String getCastingDate() { return castingDate; }
}