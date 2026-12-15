public class Combat extends Animation {
    public Combat(int id, String animationName, double durationSeconds,
                  int idProject, int idActor) {
        super(id, animationName, durationSeconds, idProject, idActor);
    }

    @Override
    public String getAnimationTypeName() { return "Боевая анимация"; }

    @Override
    public boolean requiresRetargeting() { return true; }
}