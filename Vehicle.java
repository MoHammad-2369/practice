public class Vehicle {
    private String type;
    private String name;
    private int speed; // recently added field

    public Vehicle() {
        this.type = "Car";
        this.name = "Unknown";
        this.speed = 0; // initialize speed
    }

    public Vehicle(String type, String name, int speed) {
        this.type = type;
        this.name = name;
        this.speed = speed; // initialize speed
    }

    public String getType() {
        return type;
    }
    public String getName() {
        return name;
    }
    public int getSpeed() {
        return speed;
}
}