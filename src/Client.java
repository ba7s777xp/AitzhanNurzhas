public class Client {

    private String name;
    private int age;
    private boolean hasLicense;

    public Client() {}

    public Client(String name, int age, boolean hasLicense) {
        this.name = name;
        this.age = age;
        this.hasLicense = hasLicense;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isHasLicense() {
        return hasLicense;
    }

    public void setHasLicense(boolean hasLicense) {
        this.hasLicense = hasLicense;
    }

    public void printInfo() {
        System.out.println("Client → Name: " + name + ", Age: " + age + ", Has license: " + hasLicense);
    }
}
