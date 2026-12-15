import java.util.List;

public interface ISessionPlanner {
    List<CaptureSession> planSessions(List<Animation> animations,
                                      double maxSessionDurationSeconds);
}