public class Equipment {
    private int id;
    private String equipmentName;
    private String equipmentType;
    private double accuracyMm;
    private boolean isAvailable;

    public Equipment(int id, String equipmentName, String equipmentType,
                     double accuracyMm, boolean isAvailable) {
        this.id = id;
        this.equipmentName = equipmentName;
        this.equipmentType = equipmentType;
        this.accuracyMm = accuracyMm;
        this.isAvailable = isAvailable;
    }

    public int getId() { return id; }
    public String getEquipmentName() { return equipmentName; }
    public String getEquipmentType() { return equipmentType; }
    public double getAccuracyMm() { return accuracyMm; }
    public boolean isAvailable() { return isAvailable; }
}