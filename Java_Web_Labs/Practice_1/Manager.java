public class Manager extends Employee {
    private int teamSize;

    public Manager(String name, String position, int teamSize) {
        super(name, position);
        this.teamSize = teamSize;
    }

    @Override
    public void displayInfo() {
        System.out.println("Менеджер: " + name + ", Посада: " + position + ", Розмір команди: " + teamSize + " осіб");
    }
}
