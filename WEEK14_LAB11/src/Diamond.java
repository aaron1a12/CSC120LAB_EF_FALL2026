public class Diamond {
    private int carats;
    private double value;

    public Diamond() {
        carats = 0;
        value = 0.0;
    }

    public Diamond(int carats, double value) {
        this.carats = carats;
        this.value = value;
    }

    public double getCarats() {
        return carats;
    }

    public double getValue() {
        return value;
    }

    // Example output:  20 carats, worth $400.00
    public String toString() {
        return carats + " carats, worth $" + value;
    }
}
