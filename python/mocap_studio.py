# Тестовые данные, имитирующие таблицы базы данных

# Таблица АКТЁР (ACTOR)
actors = {
    1: {"full_name": "Иванов И.И.", "height": 180, "weight": 75, "experience_years": 5, "specialization": "трюки", "is_available": True},
    2: {"full_name": "Петров П.П.", "height": 175, "weight": 70, "experience_years": 3, "specialization": "мимика", "is_available": True},
    3: {"full_name": "Сидорова А.А.", "height": 165, "weight": 55, "experience_years": 7, "specialization": "танцы", "is_available": False},
    4: {"full_name": "Козлов К.К.", "height": 185, "weight": 80, "experience_years": 4, "specialization": "трюки", "is_available": True},
}

# Таблица АНИМАЦИЯ (ANIMATION)
# id_actor является внешним ключом, связывающим анимацию с актёром
animations = {
    1: {"animation_name": "Run_Forward_01", "duration_seconds": 5.0, "id_actor": 1, "id_session": None},
    2: {"animation_name": "Fight_Punch_01", "duration_seconds": 3.5, "id_actor": 1, "id_session": None},
    3: {"animation_name": "Walk_Slow_01", "duration_seconds": 4.0, "id_actor": 2, "id_session": None},
    4: {"animation_name": "Dance_Jump_01", "duration_seconds": 6.0, "id_actor": 3, "id_session": None},
    5: {"animation_name": "Fight_Kick_01", "duration_seconds": 2.5, "id_actor": 4, "id_session": None},
}


def search_actors_by_params(height_range, weight_range, min_experience, specialization, actors_db):
    """
    Поиск актёров по параметрам (процедурная реализация).

    :param height_range: кортеж (min_height, max_height)
    :param weight_range: кортеж (min_weight, max_weight)
    :param min_experience: минимальный опыт работы (лет)
    :param specialization: требуемая специализация
    :param actors_db: словарь с данными сущности АКТЁР
    :return: отсортированный список подходящих актёров
    """
    result_list = []

    # Шаг 1: Фильтрация сущности АКТЁР по заданным параметрам
    for actor_id, actor_data in actors_db.items():
        # Проверка соответствия параметрам
        height_match = height_range[0] <= actor_data["height"] <= height_range[1]
        weight_match = weight_range[0] <= actor_data["weight"] <= weight_range[1]
        experience_match = actor_data["experience_years"] >= min_experience
        spec_match = actor_data["specialization"] == specialization
        available_match = actor_data["is_available"]

        # Если все условия выполнены, добавляем актёра в результат
        if height_match and weight_match and experience_match and spec_match and available_match:
            # Вычислить рейтинг совпадения (на основе опыта)
            rating = actor_data["experience_years"] - min_experience
            result_list.append({
                "actor_id": actor_id,
                "full_name": actor_data["full_name"],
                "height": actor_data["height"],
                "weight": actor_data["weight"],
                "experience_years": actor_data["experience_years"],
                "specialization": actor_data["specialization"],
                "rating": rating
            })

    # Шаг 2: Сортировка результата по убыванию рейтинга
    result_list.sort(key=lambda x: x["rating"], reverse=True)

    return result_list


def distribute_animations_to_sessions(animations_db, max_session_duration_seconds):
    """
    Распределение анимаций по студийным сессиям.

    :param animations_db: словарь с данными сущности АНИМАЦИЯ
    :param max_session_duration_seconds: максимальная длительность сессии (в секундах)
    :return: список сформированных сессий
    """
    # Шаг 1: Группировка анимаций по актёрам (id_actor)
    actor_animations = {}
    for anim_id, anim_data in animations_db.items():
        actor_id = anim_data["id_actor"]
        if actor_id not in actor_animations:
            actor_animations[actor_id] = []
        actor_animations[actor_id].append({
            "anim_id": anim_id,
            "animation_name": anim_data["animation_name"],
            "duration_seconds": anim_data["duration_seconds"]
        })

    # Шаг 2: Жадное заполнение сессий внутри каждой группы актёра
    sessions = []
    session_counter = 1

    for actor_id, anim_list in actor_animations.items():
        current_session = None

        for anim in anim_list:
            duration = anim["duration_seconds"]

            # Проверка: не превышает ли анимация максимальную длительность сессии
            if duration > max_session_duration_seconds:
                raise ValueError(f"Анимация {anim['animation_name']} длиннее лимита сессии")

            # Если текущая сессия не создана или анимация не помещается, создаём новую
            if current_session is None or current_session["total_duration"] + duration > max_session_duration_seconds:
                current_session = {
                    "session_id": session_counter,
                    "id_actor": actor_id,
                    "animations": [],
                    "total_duration": 0.0
                }
                sessions.append(current_session)
                session_counter += 1

            # Добавляем анимацию в текущую сессию
            current_session["animations"].append(anim)
            current_session["total_duration"] += duration

    # Шаг 3: Добавление информации об оставшемся времени в каждой сессии
    for session in sessions:
        session["time_left"] = max_session_duration_seconds - session["total_duration"]

    return sessions


# Пример использования (Точка входа)
if __name__ == "__main__":
    # ======== Алгоритм поиска актёров по параметрам ========
    # Запрос: рост 175-185 см, вес 70-80 кг, опыт не менее 3 лет, специализация "трюки"
    # height_range = (175, 185)
    # weight_range = (70, 80)
    # min_experience = 3
    # specialization = "трюки"
    #
    # result = search_actors_by_params(height_range, weight_range, min_experience, specialization, actors)
    #
    # print("Результат поиска актёров:")
    # for actor in result:
    #     print(f"  {actor['full_name']}: рост {actor['height']} см, вес {actor['weight']} кг, "
    #           f"опыт {actor['experience_years']} лет, рейтинг {actor['rating']}")

    # ======== Алгоритм распределения анимаций по сессиям ========
    # Максимальная длительность сессии: 10 секунд (для примера)
    max_session_duration = 10.0

    result = distribute_animations_to_sessions(animations, max_session_duration)

    print("Результат распределения анимаций по сессиям:")
    for session in result:
        print(f"\nСессия {session['session_id']} (актёр ID: {session['id_actor']}):")
        print(f"  Анимации: {[anim['animation_name'] for anim in session['animations']]}")
        print(f"  Общая длительность: {session['total_duration']} сек")
        print(f"  Оставшееся время: {session['time_left']} сек")
