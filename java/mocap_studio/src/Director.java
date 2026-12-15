public class Director extends Employee {
    private double hourlyRate;

    public Director(int id, String fullName, String email, double hourlyRate) {
        super(id, fullName, email, "Режиссёр захвата");
        this.hourlyRate = hourlyRate;
    }

    @Override
    public String describeResponsibilities() {
        return "Проведение кастинга, руководство съёмочными сессиями, контроль качества анимации";
    }

    public double getHourlyRate() { return hourlyRate; }
}