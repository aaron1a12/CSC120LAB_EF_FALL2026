public class Girl {
    private String name;
    private Diamond diamond;

    Girl() {
        name = "";
        diamond = null;
    }

    Girl(String name) {
        this.name = name;
    }

    public String toString() {
        if (diamond == null) {
            return name + " has no best friend";
        }
        else {
            return name + " has a diamond, " + diamond;
        }
    }

    public boolean giveDiamond(Diamond newDiamond) {
        double currentValue = 0.0;

        if (diamond != null ) {
            currentValue = diamond.getValue();
        }

        if (newDiamond.getValue() > currentValue)
        {
            diamond = newDiamond;
            return true;
        }

        return false;
    }
}
