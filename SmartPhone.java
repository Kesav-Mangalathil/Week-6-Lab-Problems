
class Phone {
    protected String brand;
    protected String model;


    public Phone() {
        System.out.println("Phone default constructor called");
        brand = "Unknown";
        model = "Unknown";
    }

    
    public Phone(String brand, String model) {
        System.out.println("Phone parameterized constructor called");
        this.brand = brand;
        this.model = model;
    }

    public void displayPhoneInfo() {
        System.out.println("Phone Brand: " + brand);
        System.out.println("Phone Model: " + model);
    }
}

class SmartPhone extends Phone {
    private String operatingSystem;

    
    public SmartPhone() {
        super(); 
        System.out.println("SmartPhone default constructor called");
        operatingSystem = "Unknown";
    }

    
    public SmartPhone(String brand, String model, String operatingSystem) {
        super(brand, model); 
        System.out.println("SmartPhone parameterized constructor called");
        this.operatingSystem = operatingSystem;
    }

    public void displaySmartPhoneInfo() {
        displayPhoneInfo();
        System.out.println("Operating System: " + operatingSystem);
    }

    public static void main(String[] args) {
        System.out.println("--- Creating smartphone using default constructor ---");
        SmartPhone s1 = new SmartPhone();
        s1.displaySmartPhoneInfo();

        System.out.println("\n--- Creating smartphone using parameterized constructor ---");
        SmartPhone s2 = new SmartPhone("Samsung", "Galaxy S24", "Android");
        s2.displaySmartPhoneInfo();
    }
}
