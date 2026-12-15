import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

/**
 * Тестовый класс для проверки алгоритмов кастинга и планирования сессий
 * в студии захвата движений.
 */
public class MocapStudioTest {

    // Тестовые данные
    private Map<Integer, Actor> actors;
    private List<Animation> animations;
    private ActorSearchService searchService;
    private SessionPlanningService planningService;

    @BeforeEach
    void setUp() {
        // Инициализация актёров
        actors = new HashMap<>();
        actors.put(1, new Actor(1, "Иванов И.И.", 180, 75, 5,
                "трюки", "ivanov@mail.ru", true));
        actors.put(2, new Actor(2, "Петров П.П.", 175, 70, 3,
                "мимика", "petrov@mail.ru", true));
        actors.put(3, new Actor(3, "Сидорова А.А.", 165, 55, 7,
                "танцы", "sidorova@mail.ru", false));
        actors.put(4, new Actor(4, "Козлов К.К.", 185, 80, 4,
                "трюки", "kozlov@mail.ru", true));

        // Инициализация анимаций
        animations = new ArrayList<>();
        animations.add(new Locomotion(1, "Run_Forward_01", 5.0, 1, 1));
        animations.add(new Combat(2, "Fight_Punch_01", 3.5, 1, 1));
        animations.add(new Locomotion(3, "Walk_Slow_01", 4.0, 1, 2));
        animations.add(new Locomotion(4, "Dance_Jump_01", 6.0, 1, 3));
        animations.add(new Combat(5, "Fight_Kick_01", 2.5, 1, 4));

        // Создание сервисов
        searchService = new ActorSearchService(actors);
        planningService = new SessionPlanningService();
    }

    // ============================================
    // ТЕСТЫ АЛГОРИТМА КАСТИНГА
    // ============================================

    @Test
    void testBasicSearch() {
        /**
         * Базовый поиск по всем параметрам.
         * Запрос: рост 175-185 см, вес 70-80 кг, опыт >= 3 лет,
         *         специализация "трюки", доступен.
         * Ожидание: 2 актёра (Иванов и Козлов).
         */
        List<Actor> result = searchService.searchByParams(
                175, 185, 70, 80, 3, "трюки"
        );

        assertEquals(2, result.size(), "Должно быть найдено 2 актёра");
        assertEquals("Иванов И.И.", result.get(0).getFullName(),
                "Первый актёр - Иванов");
        assertEquals("Козлов К.К.", result.get(1).getFullName(),
                "Второй актёр - Козлов");
    }

    @Test
    void testNoResults() {
        /**
         * Поиск без результатов (несоответствующие параметры).
         */
        List<Actor> result = searchService.searchByParams(
                200, 210, 100, 110, 10, "акробатика"
        );

        assertTrue(result.isEmpty(), "Результат должен быть пустым");
    }

    @Test
    void testUnavailableActorFiltered() {
        /**
         * Проверка фильтрации недоступных актёров.
         * Сидорова недоступна (is_available = false).
         */
        List<Actor> result = searchService.searchByParams(
                160, 170, 50, 60, 5, "танцы"
        );

        assertEquals(0, result.size(),
                "Сидорова недоступна, результат должен быть пустым");
    }

    @Test
    void testBoundaryValues() {
        /**
         * Граничные значения параметров (точное совпадение).
         */
        List<Actor> result = searchService.searchByParams(
                175, 175, 70, 70, 3, "мимика"
        );

        assertEquals(1, result.size(), "Должен быть найден 1 актёр");
        assertEquals("Петров П.П.", result.get(0).getFullName(),
                "Найденный актёр - Петров");
    }

    @Test
    void testEmptyActorsDatabase() {
        /**
         * Пустая база актёров.
         */
        ActorSearchService emptyService = new ActorSearchService(
                new HashMap<>()
        );

        List<Actor> result = emptyService.searchByParams(
                170, 180, 60, 80, 1, "трюки"
        );

        assertTrue(result.isEmpty(), "При пустой БД результат должен быть пустым");
    }

    // ============================================
    // ТЕСТЫ АЛГОРИТМА ПЛАНИРОВАНИЯ СЕССИЙ
    // ============================================

    @Test
    void testBasicDistribution() {
        /**
         * Базовое распределение анимаций.
         * Лимит: 10 секунд.
         * Ожидание: 4 сессии (по одной на каждого актёра).
         */
        List<CaptureSession> sessions = planningService.planSessions(
                animations, 10.0
        );

        assertEquals(4, sessions.size(), "Должно быть 4 сессии");
        assertEquals(1, sessions.get(0).getIdActor(),
                "Сессия 1 - актёр 1 (Иванов)");
        assertEquals(2, sessions.get(1).getIdActor(),
                "Сессия 2 - актёр 2 (Петров)");
        assertEquals(3, sessions.get(2).getIdActor(),
                "Сессия 3 - актёр 3 (Сидорова)");
        assertEquals(4, sessions.get(3).getIdActor(),
                "Сессия 4 - актёр 4 (Козлов)");
    }

    @Test
    void testSmallMaxDuration() {
        /**
         * Негативный тест: лимит меньше, чем самая длинная анимация.
         * Анимация Run_Forward_01 = 5.0 сек, Dance_Jump_01 = 6.0 сек.
         * При лимите 4.0 сек алгоритм должен выбросить исключение.
         */
        assertThrows(IllegalArgumentException.class, () -> {
            planningService.planSessions(animations, 4.0);
        }, "Должно быть выброшено исключение, т.к. есть анимации длиннее лимита");
    }

    @Test
    void testLargeMaxDuration() {
        /**
         * Большой лимит длительности (100 сек).
         * Все анимации одного актёра в одной сессии.
         */
        List<CaptureSession> sessions = planningService.planSessions(
                animations, 100.0
        );

        assertEquals(4, sessions.size(),
                "При большом лимите должно быть 4 сессии");
    }

    @Test
    void testAnimationLongerThanSession() {
        /**
         * Негативный тест: анимация длиннее лимита сессии.
         * Лимит: 2 сек (меньше самой короткой анимации 2.5 сек).
         */
        assertThrows(IllegalArgumentException.class, () -> {
            planningService.planSessions(animations, 2.0);
        }, "Должно быть выброшено исключение");
    }

    @Test
    void testSessionDurationNotExceeded() {
        /**
         * Проверка, что длительность сессии не превышена.
         */
        List<CaptureSession> sessions = planningService.planSessions(
                animations, 10.0
        );

        for (CaptureSession session : sessions) {
            assertTrue(session.getDurationHours() * 3600 <= 10.0,
                    "Длительность сессии не должна превышать лимит");
        }
    }

    @Test
    void testActorSeparation() {
        /**
         * Анимации разных актёров не смешиваются в одной сессии.
         */
        List<CaptureSession> sessions = planningService.planSessions(
                animations, 100.0
        );

        for (CaptureSession session : sessions) {
            Set<Integer> actorIds = new HashSet<>();
            for (Integer animId : session.getAnimationIds()) {
                for (Animation anim : animations) {
                    if (anim.getId() == animId) {
                        actorIds.add(anim.getIdActor());
                    }
                }
            }
            assertEquals(1, actorIds.size(),
                    "В сессии должны быть анимации только одного актёра");
        }
    }

    @Test
    void testEmptyAnimationsList() {
        /**
         * Пустой список анимаций.
         */
        List<CaptureSession> sessions = planningService.planSessions(
                new ArrayList<>(), 10.0
        );

        assertTrue(sessions.isEmpty(), "При пустом списке анимаций " +
                "результат должен быть пустым");
    }

    @Test
    void testSingleAnimation() {
        /**
         * Одна анимация.
         */
        List<Animation> singleAnimation = new ArrayList<>();
        singleAnimation.add(new Locomotion(1, "Test", 5.0, 1, 1));

        List<CaptureSession> sessions = planningService.planSessions(
                singleAnimation, 10.0
        );

        assertEquals(1, sessions.size(), "Должна быть 1 сессия");
        assertEquals(5.0, sessions.get(0).getDurationHours() * 3600,
                0.01, "Длительность должна быть 5.0 сек");
    }

    // ============================================
    // ТЕСТЫ НА КОРРЕКТНОСТЬ БИЗНЕС-ЛОГИКИ
    // ============================================

    @Test
    void testAnimationSessionLinking() {
        /**
         * После планирования у каждой анимации должен быть idSession.
         */
        planningService.planSessions(animations, 10.0);

        for (Animation anim : animations) {
            assertNotNull(anim.getIdSession(),
                    "У анимации должен быть idSession после планирования");
        }
    }

    @Test
    void testSessionIdUniqueness() {
        /**
         * Все сессии должны иметь уникальные ID.
         */
        List<CaptureSession> sessions = planningService.planSessions(
                animations, 10.0
        );

        Set<Integer> sessionIds = new HashSet<>();
        for (CaptureSession session : sessions) {
            sessionIds.add(session.getId());
        }

        assertEquals(sessions.size(), sessionIds.size(),
                "Все ID сессий должны быть уникальными");
    }

    @Test
    void testTotalDurationCalculation() {
        /**
         * Сумма длительностей анимаций в сессии должна равняться
         * totalDuration сессии.
         */
        List<CaptureSession> sessions = planningService.planSessions(
                animations, 10.0
        );

        for (CaptureSession session : sessions) {
            double expectedDuration = 0.0;
            for (Integer animId : session.getAnimationIds()) {
                for (Animation anim : animations) {
                    if (anim.getId() == animId) {
                        expectedDuration += anim.getDurationSeconds();
                    }
                }
            }
            assertEquals(expectedDuration,
                    session.getDurationHours() * 3600,
                    0.01,
                    "Общая длительность сессии должна совпадать " +
                            "с суммой длительностей анимаций");
        }
    }
}