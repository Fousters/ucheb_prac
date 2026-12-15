public class Locomotion extends Animation {
    public Locomotion(int id, String animationName, double durationSeconds,
                      int idProject, int idActor) {
        super(id, animationName, durationSeconds, idProject, idActor);
    }

    @Override
    public String getAnimationTypeName() { return "Локомоция"; }

    @Override
    public boolean requiresRetargeting() { return true; }
}