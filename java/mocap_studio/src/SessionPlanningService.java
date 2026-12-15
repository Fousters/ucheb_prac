import java.util.*;

public class SessionPlanningService implements ISessionPlanner {

    @Override
    public List<CaptureSession> planSessions(List<Animation> animations,
                                             double maxSessionDurationSeconds) {
        // Шаг 1: Группировка анимаций по актёрам
        Map<Integer, List<Animation>> actorAnimations = new LinkedHashMap<>();

        for (Animation anim : animations) {
            actorAnimations
                    .computeIfAbsent(anim.getIdActor(), k -> new ArrayList<>())
                    .add(anim);
        }

        // Шаг 2: Жадное распределение по сессиям
        List<CaptureSession> sessions = new ArrayList<>();
        int sessionCounter = 1;

        for (Map.Entry<Integer, List<Animation>> entry
                : actorAnimations.entrySet()) {
            int actorId = entry.getKey();
            List<Animation> actorAnimList = entry.getValue();

            CaptureSession currentSession = null;

            for (Animation anim : actorAnimList) {
                double duration = anim.getDurationSeconds();

                if (duration > maxSessionDurationSeconds) {
                    throw new IllegalArgumentException(
                            "Анимация " + anim.getAnimationName()
                                    + " длиннее максимальной сессии");
                }

                // Создаём новую сессию, если текущей нет или она переполнена
                if (currentSession == null ||
                        currentSession.getDurationHours() * 3600
                                + duration > maxSessionDurationSeconds) {
                    currentSession = new CaptureSession(
                            sessionCounter++,
                            java.time.LocalDate.now().toString(),
                            0, "Студия A", 1, 1, 1, actorId);
                    sessions.add(currentSession);
                }

                currentSession.addAnimation(anim.getId());
                currentSession.setDurationHours(
                        currentSession.getDurationHours() + duration / 3600.0);
                anim.setIdSession(currentSession.getId());
            }
        }

        return sessions;
    }
}