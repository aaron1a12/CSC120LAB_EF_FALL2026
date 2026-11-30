public class Incandescent extends Light {
    private static final double HEAT_PER_LUMEN = 87.4;

    public Incandescent(int lumens) {
        super(lumens);
    }

    public double heatOutput() { return  HEAT_PER_LUMEN * getLumens(); }
    public boolean isFlourescent() {return false;}
}
