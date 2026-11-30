import java.util.ArrayList;

public class LightStrip {
    private ArrayList<Light> strip;

    public LightStrip() { strip = new ArrayList<Light>();}
    public void display() {
        int index;

        for (index = 0; index < strip.size(); index++) {
            System.out.println(index + ": " + ((strip.get(index).isFlourescent()) ? "Fluorescent" : "Incandescent")
            + "light of " + strip.get(index).getLumens());
        }

        System.out.println("Total lumens = " + lightOutput());
        System.out.println("Flourescent = " + numberFlourescent());
        System.out.println("Heat output  = " + heatOutput());
    }
    public void addLight(Light light) {strip.add(light);}
    public void removeLight(int index) {
        if (index >= 0 && index < strip.size()) {
            strip.remove(index);
        }
    }

    private double heatOutput() {
        int index;
        double totalHeat = 0.0;

        for (index = 0; index < strip.size(); index++) {
            totalHeat += strip.get(index).heatOutput();
        }

        return totalHeat;
    }

    private double lightOutput(){
        int index;
        double totalLight = 0.0;

        for (index = 0; index < strip.size(); index++) {
            totalLight += strip.get(index).getLumens();
        }

        return totalLight;
    }
    private int numberFlourescent() {
        int index;
        int numberOfFlourescents = 0;

        for (index = 0; index < strip.size(); index++) {
            if (strip.get(index).isFlourescent()) {
                numberOfFlourescents++;
            }
        }

        return numberOfFlourescents;
    }
}
