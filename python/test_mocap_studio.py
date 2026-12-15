import pytest
from mocap_studio import (
    search_actors_by_params,
    distribute_animations_to_sessions,
    actors,
    animations
)


# ======== Тесты для алгоритма кастинга (TC-1.x) ========

class TestSearchActorsByParams:
    """Тесты для алгоритма поиска актёров по параметрам"""

    def test_basic_search(self):
        """TC-1.1: Базовый поиск по всем параметрам"""
        height_range = (175, 185)
        weight_range = (70, 80)
        min_experience = 3
        specialization = "трюки"

        result = search_actors_by_params(
            height_range, weight_range, min_experience, specialization, actors
        )

        assert len(result) == 2
        assert result[0]["full_name"] == "Иванов И.И."
        assert result[0]["rating"] == 2
        assert result[1]["full_name"] == "Козлов К.К."
        assert result[1]["rating"] == 1

    def test_no_results(self):
        """TC-1.2: Поиск без результатов (несоответствующие параметры)"""
        height_range = (200, 210)
        weight_range = (100, 110)
        min_experience = 10
        specialization = "акробатика"

        result = search_actors_by_params(
            height_range, weight_range, min_experience, specialization, actors
        )

        assert len(result) == 0

    def test_only_height_filter(self):
        """TC-1.3: Фильтрация только по росту"""
        height_range = (180, 190)
        weight_range = (0, 200)
        min_experience = 0
        specialization = "трюки"

        result = search_actors_by_params(
            height_range, weight_range, min_experience, specialization, actors
        )

        assert len(result) == 2  # Иванов и Козлов

    def test_unavailable_actor(self):
        """TC-1.4: Проверка фильтрации недоступных актёров"""
        height_range = (160, 170)
        weight_range = (50, 60)
        min_experience = 5
        specialization = "танцы"

        result = search_actors_by_params(
            height_range, weight_range, min_experience, specialization, actors
        )

        assert len(result) == 0  # Сидорова недоступна

    def test_boundary_values(self):
        """TC-1.5: Граничные значения параметров"""
        height_range = (175, 175)  # Точное значение
        weight_range = (70, 70)
        min_experience = 3
        specialization = "мимика"

        result = search_actors_by_params(
            height_range, weight_range, min_experience, specialization, actors
        )

        assert len(result) == 1
        assert result[0]["full_name"] == "Петров П.П."


# ======== Тесты для алгоритма распределения сессий (TC-2.x) ========

class TestDistributeAnimationsToSessions:
    """Тесты для алгоритма распределения анимаций по сессиям"""

    def test_basic_distribution(self):
        """TC-2.1: Базовое распределение анимаций"""
        max_duration = 10.0

        result = distribute_animations_to_sessions(animations, max_duration)

        assert len(result) == 4
        assert result[0]["id_actor"] == 1
        assert result[1]["id_actor"] == 2
        assert result[2]["id_actor"] == 3
        assert result[3]["id_actor"] == 4

    def test_small_max_duration(self):
        """TC-2.2: Анимация длиннее лимита сессии — должно быть исключение"""
        max_duration = 4.0  # Меньше, чем Run_Forward_01 (5.0) и Dance_Jump_01 (6.0)

        with pytest.raises(ValueError) as exc_info:
            distribute_animations_to_sessions(animations, max_duration)

        assert "длиннее лимита сессии" in str(exc_info.value)

    def test_large_max_duration(self):
        """TC-2.3: Большой лимит длительности (100 сек)"""
        max_duration = 100.0

        result = distribute_animations_to_sessions(animations, max_duration)

        # Все анимации одного актёра в одной сессии
        assert len(result) == 4

    def test_animation_longer_than_session(self):
        """TC-2.4: Анимация длиннее лимита сессии (негативный тест)"""
        max_duration = 2.0  # Меньше, чем самая короткая анимация

        with pytest.raises(ValueError) as exc_info:
            distribute_animations_to_sessions(animations, max_duration)

        assert "длиннее лимита сессии" in str(exc_info.value)

    def test_session_duration_not_exceeded(self):
        """TC-2.5: Проверка, что длительность сессии не превышена"""
        max_duration = 10.0

        result = distribute_animations_to_sessions(animations, max_duration)

        for session in result:
            assert session["total_duration"] <= max_duration
            assert session["time_left"] >= 0

    def test_actor_separation(self):
        """TC-2.6: Анимации разных актёров не смешиваются"""
        max_duration = 100.0  # Большой лимит

        result = distribute_animations_to_sessions(animations, max_duration)

        # Проверяем, что в каждой сессии только один актёр
        for session in result:
            actor_ids = set()
            for anim in session["animations"]:
                actor_ids.add(animations[anim["anim_id"]]["id_actor"])
            assert len(actor_ids) == 1


if __name__ == "__main__":
    pytest.main([__file__, "-v"])