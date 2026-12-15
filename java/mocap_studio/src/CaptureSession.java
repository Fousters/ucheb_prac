import java.util.ArrayList;
import java.util.List;

public class CaptureSession {
    private int id;
    private String sessionDate;
    private double durationHours;
    private String studioRoom;
    private int idProject;
    private int idDirector;
    private int idEngineer;
    private int idActor;
    private List<Integer> animationIds;

    public CaptureSession(int id, String sessionDate, double durationHours,
                          String studioRoom, int idProject,
                          int idDirector, int idEngineer, int idActor) {
        this.id = id;
        this.sessionDate = sessionDate;
        this.durationHours = durationHours;
        this.studioRoom = studioRoom;
        this.idProject = idProject;
        this.idDirector = idDirector;
        this.idEngineer = idEngineer;
        this.idActor = idActor;
        this.animationIds = new ArrayList<>();
    }

    public int getId() { return id; }
    public int getIdActor() { return idActor; }
    public double getDurationHours() { return durationHours; }
    public void setDurationHours(double durationHours) {
        this.durationHours = durationHours;
    }
    public List<Integer> getAnimationIds() { return animationIds; }
    public void addAnimation(int animationId) {
        animationIds.add(animationId);
    }
}