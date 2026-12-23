import java.util.Random;
public class MarketSimulator {
    private final Asset asset;
    private final double bid;
    private final double ask;
    private final double informedProbability;
    private final long seed;

    public MarketSimulator(Asset asset, double bid, double ask, double informedProbability, long seed) {
        if (asset == null) {
            throw new IllegalArgumentException("Asset cannot be null.");
        }
        if (!Double.isFinite(bid) || !Double.isFinite(ask)) {
            throw new IllegalArgumentException("Bid and ask must be finite.");
        }
        if (bid > ask) {
            throw new IllegalArgumentException("Bid cannot exceed ask.");
        }
        if (!Double.isFinite(informedProbability)
                || informedProbability < 0
                || informedProbability > 1) {

            throw new IllegalArgumentException(
                    "Informed probability must be between 0 and 1."
            );
        }

        this.asset = asset;
        this.bid = bid;
        this.ask = ask;
        this.informedProbability = informedProbability;
        this.seed = seed;
    }

    public SimulationResult run(int trials) {
        if (trials <= 0) {
            throw new IllegalArgumentException("Trials must be greater than zero.");
        }
        Random random = new Random(seed);
        SimulationResult result = new SimulationResult(asset.getHighValue());
        Trader informedTrader = new Trader(true);
        Trader uninformedTrader = new Trader(false);
        for (int i = 0; i < trials; i++) {
            double value = asset.generateValue(random);
            boolean informed = random.nextDouble() < informedProbability;
            Trader trader;
            if (informed) {
                trader = informedTrader;
            } else {
                trader = uninformedTrader;
            }
            TradeAction action = trader.decideAction(value, bid, ask, random);
            Trade trade = new Trade(value, bid, ask, action, trader.isInformed());
            result.recordTrade(trade);
        }
        return result;
    }
}
