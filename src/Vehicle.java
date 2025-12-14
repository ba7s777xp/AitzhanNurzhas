public class Vehicle {

    private String model;
    private String type;
    private double dailyPrice;

    public Vehicle() {}

    public Vehicle(String model, String type, double dailyPrice) {
        this.model = model;
        this.type = type;
        this.dailyPrice = dailyPrice;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getDailyPrice() {
        return dailyPrice;
    }

    public void setDailyPrice(double dailyPrice) {
        this.dailyPrice = dailyPrice;
    }

    public void printInfo() {
        System.out.println("Vehicle → Model: " + model + ", Type: " + type + ", Price per day: " + dailyPrice + "$");
    }

    public int comparePrice(Vehicle other) {
        return Double.compare(this.dailyPrice, other.dailyPrice);
    }
}
