// Файл: AnimationStatus.java
public enum AnimationStatus {
    PLANNED("Запланировано"),
    CAPTURED("Снято"),
    SOLVING("В обработке"),
    CLEANED("Очищено"),
    RETARGETED("Ретаргетинг"),
    DELIVERED("Готово");

    private final String displayName;

    AnimationStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() { return displayName; }
}
