import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Подготовка тестовых данных — сущность АКТЁР
        Map<Integer, Actor> actors = new HashMap<>();
        actors.put(1, new Actor(1, "Иванов И.И.", 180, 75, 5,
                "трюки", "ivanov@mail.ru", true));
        actors.put(2, new Actor(2, "Петров П.П.", 175, 70, 3,
                "мимика", "petrov@mail.ru", true));
        actors.put(3, new Actor(3, "Сидорова А.А.", 165, 55, 7,
                "танцы", "sidorova@mail.ru", false));
        actors.put(4, new Actor(4, "Козлов К.К.", 185, 80, 4,
                "трюки", "kozlov@mail.ru", true));

        // Тест 1: Алгоритм кастинга
        System.out.println("=== Тест 1: Алгоритм кастинга ===");
        IActorSearcher searcher = new ActorSearchService(actors);
        List<Actor> found = searcher.searchByParams(
                175, 185, 70, 80, 3, "трюки");
        for (Actor actor : found) {
            System.out.println(actor.getFullName()
                    + " | опыт " + actor.getExperienceYears() + " лет");
        }

        // Подготовка данных для планирования сессий
        List<Animation> animations = new ArrayList<>();
        animations.add(new Locomotion(1, "Run_Forward_01", 5.0, 1, 1));
        animations.add(new Combat(2, "Fight_Punch_01", 3.5, 1, 1));
        animations.add(new Locomotion(3, "Walk_Slow_01", 4.0, 1, 2));
        animations.add(new Locomotion(4, "Dance_Jump_01", 6.0, 1, 3));
        animations.add(new Combat(5, "Fight_Kick_01", 2.5, 1, 4));

        // Тест 2: Алгоритм планирования сессий
        System.out.println("\n=== Тест 2: Алгоритм планирования сессий ===");
        ISessionPlanner planner = new SessionPlanningService();
        List<CaptureSession> sessions = planner.planSessions(animations, 10.0);
        for (CaptureSession s : sessions) {
            System.out.println("Сессия " + s.getId()
                    + " | Актёр ID: " + s.getIdActor()
                    + " | Анимации: " + s.getAnimationIds()
                    + " | Длительность: "
                    + String.format("%.1f", s.getDurationHours() * 3600)
                    + " сек.");
        }
    }
}