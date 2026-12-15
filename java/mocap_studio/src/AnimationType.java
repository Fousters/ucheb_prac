public enum AnimationType {
    LOCOMOTION("Локомоция"),
    COMBAT("Боевая"),
    FACIAL("Мимика"),
    DANCE("Танец");

    private final String displayName;

    AnimationType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() { return displayName; }
}