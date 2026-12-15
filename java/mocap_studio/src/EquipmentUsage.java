public class EquipmentUsage {
    private int idSession;
    private int idEquipment;
    private String calibrationNotes;

    public EquipmentUsage(int idSession, int idEquipment, String calibrationNotes) {
        this.idSession = idSession;
        this.idEquipment = idEquipment;
        this.calibrationNotes = calibrationNotes;
    }

    public int getIdSession() { return idSession; }
    public int getIdEquipment() { return idEquipment; }
    public String getCalibrationNotes() { return calibrationNotes; }
}
