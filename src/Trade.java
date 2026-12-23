public class Trade {
    private final double trueValue;
    private final double bid;
    private final double ask;
    private final TradeAction action;
    private final boolean informed;

    public Trade(double trueValue, double bid, double ask, TradeAction action, boolean informed) {
        if (!(Double.isFinite(trueValue)) || !(Double.isFinite(bid)) || !(Double.isFinite(ask))) {
            throw new IllegalArgumentException("Invalid input.");
        }
        if (bid > ask) {
            throw new IllegalArgumentException("Bid cannot exceed Ask.");
        }
        if (action == null) {
            throw new IllegalArgumentException("Select an action.");
        }

        this.trueValue = trueValue;
        this.bid = bid;
        this.ask = ask;
        this.action = action;
        this.informed = informed;
    }

    public double calculateProfit() {
        if (action == TradeAction.BUY) {
            return ask - trueValue;
        }
        if (action == TradeAction.SELL) {
            return trueValue - bid;
        }
        return 0;
    }

    public boolean isExecuted() {
        return action == TradeAction.BUY || action == TradeAction.SELL;
    }

    public boolean isProfitable() {
        return calculateProfit() > 0;
    }

    public TradeAction getAction() {
        return action;
    }

    public boolean isInformed() {
        return informed;
    }

    public double getTrueValue() {
        return trueValue;
    }
}
