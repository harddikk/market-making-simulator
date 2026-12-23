import java.util.Random;

public class Asset {
    private final double lowValue;
    private final double highValue;
    private final double highProbability;

    public Asset(double lowValue, double highValue, double highProbability) {
        if (!(Double.isFinite(lowValue)) || !(Double.isFinite(highValue)) || !(Double.isFinite(highProbability))) {
            throw new IllegalArgumentException("Invalid Input.");
        }
        if (lowValue >= highValue) {
            throw new IllegalArgumentException("Lower Value cannot be greater than Higher Value.");
        }
        if (highProbability < 0 || highProbability > 1) {
            throw new IllegalArgumentException("Please enter probability in the range of [0,1]  ");
        }

        this.lowValue = lowValue;
        this.highValue = highValue;
        this.highProbability = highProbability;
    }

    public double generateValue(Random random) {
        double r = random.nextDouble();

        if (r< highProbability) {
            return highValue;
        }else {
            return lowValue;
        }
    }

    public double calculateExpectedValue() {
        return ((highValue*highProbability) + (lowValue*(1-highProbability)));
    }

    public double getHighValue() {
        return highValue;
    }
}
