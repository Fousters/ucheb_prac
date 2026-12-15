public abstract class Animation {
    private int id;
    private String animationName;
    private double durationSeconds;
    private String description;
    private String filePath;
    private AnimationStatus status;
    private int idProject;
    private int idActor;
    private Integer idSession;

    public Animation(int id, String animationName, double durationSeconds,
                     int idProject, int idActor) {
        this.id = id;
        this.animationName = animationName;
        this.durationSeconds = durationSeconds;
        this.idProject = idProject;
        this.idActor = idActor;
        this.status = AnimationStatus.PLANNED;
    }

    public int getId() { return id; }
    public String getAnimationName() { return animationName; }
    public double getDurationSeconds() { return durationSeconds; }
    public AnimationStatus getStatus() { return status; }
    public void setStatus(AnimationStatus status) { this.status = status; }
    public int getIdProject() { return idProject; }
    public int getIdActor() { return idActor; }
    public Integer getIdSession() { return idSession; }
    public void setIdSession(Integer idSession) { this.idSession = idSession; }

    // Абстрактные методы — каждый тип анимации имеет свою специфику
    public abstract String getAnimationTypeName();
    public abstract boolean requiresRetargeting();
}
