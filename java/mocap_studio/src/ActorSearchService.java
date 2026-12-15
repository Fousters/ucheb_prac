// Файл: ActorSearchService.java
import java.util.*;

public class ActorSearchService implements IActorSearcher {
    private final Map<Integer, Actor> actors;

    public ActorSearchService(Map<Integer, Actor> actors) {
        this.actors = actors;
    }

    @Override
    public List<Actor> searchByParams(double minHeight, double maxHeight,
                                      double minWeight, double maxWeight,
                                      int minExperience, String specialization) {
        List<ActorMatch> matches = new ArrayList<>();

        for (Actor actor : actors.values()) {
            boolean heightMatch = actor.getHeight() >= minHeight
                    && actor.getHeight() <= maxHeight;
            boolean weightMatch = actor.getWeight() >= minWeight
                    && actor.getWeight() <= maxWeight;
            boolean experienceMatch = actor.getExperienceYears() >= minExperience;
            boolean specMatch = actor.getSpecialization().equals(specialization);
            boolean availableMatch = actor.isAvailable();

            if (heightMatch && weightMatch && experienceMatch
                    && specMatch && availableMatch) {
                int rating = actor.getExperienceYears() - minExperience;
                matches.add(new ActorMatch(actor, rating));
            }
        }

        // Сортировка по убыванию рейтинга
        matches.sort(Comparator.comparingInt(ActorMatch::getRating).reversed());

        List<Actor> result = new ArrayList<>();
        for (ActorMatch match : matches) {
            result.add(match.getActor());
        }
        return result;
    }

    // Внутренний класс-обёртка для хранения пары (актёр, рейтинг)
    private static class ActorMatch {
        private final Actor actor;
        private final int rating;

        public ActorMatch(Actor actor, int rating) {
            this.actor = actor;
            this.rating = rating;
        }

        public Actor getActor() { return actor; }
        public int getRating() { return rating; }
    }
}