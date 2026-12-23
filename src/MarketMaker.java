public class MarketMaker {
    private final double lowValue; // L
    private final double highValue; // H
    private final double informedProbability; // x
    private final double targetProfit; // p

    public MarketMaker(double lowValue, double highValue, double informedProbability, double targetProfit) {
        this.lowValue = lowValue;
        this.highValue = highValue;
        this.informedProbability = informedProbability;
        this.targetProfit = targetProfit;
    }

    private double calculateMean() {
        // μ = (L+H)/2
        return (lowValue + highValue) / 2;
    }

    private double calculateHalfRange() {
        // d = (H-L)/2
        return (highValue - lowValue) / 2;
    }

    public double calculateBid() {
        //bid = μ - dx - p
        return (calculateMean() - calculateHalfRange() * informedProbability - targetProfit);
    }

    public double calculateAsk() {
        // ask = μ + dx + p
        return (calculateMean() + calculateHalfRange() * informedProbability + targetProfit);
    }

    public double calculateSpread() {
        // spread = ask - bid
        return calculateAsk() - calculateBid();
    }

    public double calculateCriticalProbability() {
        // x(critical) = 1-p/d
        return (1 - targetProfit / calculateHalfRange());
    }

    public boolean isInformedTradeProfitable() {
        // x < x(critical)
        return calculateAsk() < highValue || calculateBid() > lowValue;
    }
}
