public class RentalService {

    private String serviceName;
    private String city;

    public RentalService() {}

    public RentalService(String serviceName, String city) {
        this.serviceName = serviceName;
        this.city = city;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void printInfo() {
        System.out.println("RentalService → Name: " + serviceName + ", City: " + city);
    }

    public double calculateRentalCost(Vehicle vehicle, int days) {
        return vehicle.getDailyPrice() * days;
    }
}
