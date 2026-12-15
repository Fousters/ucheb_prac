public class Actor {
    private int id;
    private String fullName;
    private double height;
    private double weight;
    private int experienceYears;
    private String specialization;
    private String contactInfo;
    private boolean isAvailable;

    public Actor(int id, String fullName, double height, double weight,
                 int experienceYears, String specialization,
                 String contactInfo, boolean isAvailable) {
        this.id = id;
        this.fullName = fullName;
        this.height = height;
        this.weight = weight;
        this.experienceYears = experienceYears;
        this.specialization = specialization;
        this.contactInfo = contactInfo;
        this.isAvailable = isAvailable;
    }

    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public double getHeight() { return height; }
    public double getWeight() { return weight; }
    public int getExperienceYears() { return experienceYears; }
    public String getSpecialization() { return specialization; }
    public String getContactInfo() { return contactInfo; }
    public boolean isAvailable() { return isAvailable; }
}
