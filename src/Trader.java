import java.util.Random;

public class Trader {

    private final boolean informed;

    public Trader(boolean informed) {
        this.informed = informed;
    }

    public boolean isInformed() {
        return informed;
    }

    public TradeAction decideAction(double trueValue, double bid, double ask, Random random) {
        if (informed) {
            if (trueValue > ask) {
                return TradeAction.BUY;
            }
            if (trueValue < bid) {
                return TradeAction.SELL;
            }
            return TradeAction.ABSTAIN;
        } else {
            if (random.nextDouble() < 0.5) {
                return TradeAction.BUY;
            } else {
                return TradeAction.SELL;
            }
        }
    }
}
