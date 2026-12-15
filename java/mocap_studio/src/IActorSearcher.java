import java.util.List;

public interface IActorSearcher {
    List<Actor> searchByParams(double minHeight, double maxHeight,
                               double minWeight, double maxWeight,
                               int minExperience, String specialization);
}
