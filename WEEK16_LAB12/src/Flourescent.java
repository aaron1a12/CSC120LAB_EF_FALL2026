public class Flourescent extends Light {
    private static final double HEAT_PER_LUMEN = 0.0;

    public Flourescent(int lumens) {
        super(lumens);
    }

    public double heatOutput() { return  HEAT_PER_LUMEN * getLumens(); }
    public boolean isFlourescent() {return true;}
}