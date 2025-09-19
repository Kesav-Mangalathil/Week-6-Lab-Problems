
class Color {
    protected String name;

    public Color(String name) {
        this.name = name;
        System.out.println("Color constructor: " + name);
    }

    public void displayColor() {
        System.out.println("Color Name: " + name);
    }
}

class PrimaryColor extends Color {
    protected int intensity;

    public PrimaryColor(String name, int intensity) {
        super(name); 
        this.intensity = intensity;
        System.out.println("PrimaryColor constructor: intensity = " + intensity);
    }

    public void displayPrimaryColor() {
        displayColor();
        System.out.println("Intensity: " + intensity);
    }
}

class RedColor extends PrimaryColor {
    private String shade; 

    public RedColor(String name, int intensity, String shade) {
        super(name, intensity); 
        this.shade = shade;
        System.out.println("RedColor constructor: shade = " + shade);
    }

    public void displayRedColor() {
        displayPrimaryColor();
        System.out.println("Shade: " + shade);
    }

    public static void main(String[] args) {
        RedColor red = new RedColor("Red", 90, "Crimson");
        red.displayRedColor();
    }
}

