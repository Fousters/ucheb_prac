public class Engineer extends Employee {
    private String specialization;

    public Engineer(int id, String fullName, String email, String specialization) {
        super(id, fullName, email, "Инженер по анимации");
        this.specialization = specialization;
    }

    @Override
    public String describeResponsibilities() {
        return "Настройка оборудования, очистка данных, ретаргетинг анимации";
    }
}