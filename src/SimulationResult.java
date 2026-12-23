public class SimulationResult {

    private final double highValue;

    private int totalCustomers;

    private int buys;
    private int sells;
    private int abstains;

    private int informedCount;
    private int informedBuys;
    private int highValueBuys;

    private int profitableTrades;
    private int losingTrades;
    private int breakEvenTrades;

    private double totalProfit;
    private double buyProfit;
    private double sellProfit;

    public SimulationResult(double highValue) {
        if (!Double.isFinite(highValue)) {
            throw new IllegalArgumentException("Invalid high value.");
        }
        this.highValue = highValue;
    }

    public void recordTrade(Trade trade) {

        if (trade == null) {
            throw new IllegalArgumentException("Trade cannot be null.");
        }
        totalCustomers++;
        if (trade.isInformed()) {
            informedCount++;
        }

        double profit = trade.calculateProfit();
        totalProfit += profit;

        switch (trade.getAction()) {
            case BUY -> {
                buys++;
                buyProfit += profit;
                if (trade.isInformed()) {
                    informedBuys++;
                }
                if (trade.getTrueValue() == highValue) {
                    highValueBuys++;
                }
            }
            case SELL -> {
                sells++;
                sellProfit += profit;
            }
            case ABSTAIN -> {
                abstains++;
            }
        }
        if (trade.isExecuted()) {
            if (profit > 0) {
                profitableTrades++;
            } else if (profit < 0) {
                losingTrades++;
            } else {
                breakEvenTrades++;
            }
        }
    }

    public double getTotalProfit() {
        return totalProfit;
    }

    public int getTotalCustomers() {
        return totalCustomers;
    }

    public int getExecutedTrades() {
        return buys + sells;
    }
    // Private helper method to prevent division by zero
    private static double safeDivide(double numerator,
                                     double denominator) {

        if (denominator == 0) {
            return Double.NaN;
        }

        return numerator / denominator;
    }

    public double getBuyProbability() {
        return safeDivide(buys, totalCustomers);
    }

    public double getSellProbability() {
        return safeDivide(sells, totalCustomers);
    }

    public double getAbstainProbability() {
        return safeDivide(abstains, totalCustomers);
    }

    public double getInformedProbability() {
        return safeDivide(informedCount, totalCustomers);
    }

    public double getInformedGivenBuy() {
        return safeDivide(informedBuys, buys);
    }

    public double getHighGivenBuy() {
        return safeDivide(highValueBuys, buys);
    }

    public double getAverageBuyProfit() {
        return safeDivide(buyProfit, buys);
    }

    public double getAverageSellProfit() {
        return safeDivide(sellProfit, sells);
    }

    public double getAverageProfitPerCustomer() {
        return safeDivide(totalProfit, totalCustomers);
    }

    public double getAverageProfitPerTrade() {
        return safeDivide(totalProfit, getExecutedTrades());
    }

    public double getWinRate() {
        return safeDivide(profitableTrades, getExecutedTrades());
    }

    public double getLossRate() {
        return safeDivide(losingTrades, getExecutedTrades());
    }

    public double getBreakEvenRate() {
        return safeDivide(breakEvenTrades, getExecutedTrades());
    }

    public void displayResults() {

        System.out.println("========================================");
        System.out.println("       MARKET MAKING SIMULATOR");
        System.out.println("========================================");

        System.out.println("\n--- CUSTOMER STATISTICS ---");

        System.out.println("Total customers: " + totalCustomers);
        System.out.println("Informed: " + informedCount);
        System.out.println("Uninformed: "
                + (totalCustomers - informedCount));

        System.out.printf("P(I): %.4f%%%n",
                getInformedProbability() * 100);

        System.out.println("\n--- ACTION STATISTICS ---");

        System.out.println("Buys: " + buys);
        System.out.println("Sells: " + sells);
        System.out.println("Abstains: " + abstains);
        System.out.println("Executed trades: " + getExecutedTrades());

        System.out.printf("P(B): %.4f%%%n",
                getBuyProbability() * 100);

        System.out.printf("P(S): %.4f%%%n",
                getSellProbability() * 100);

        System.out.printf("P(Abstain): %.4f%%%n",
                getAbstainProbability() * 100);

        System.out.println("\n--- CONDITIONAL PROBABILITIES ---");

        System.out.printf("P(I|B): %.4f%%%n",
                getInformedGivenBuy() * 100);

        System.out.printf("P(H|B): %.4f%%%n",
                getHighGivenBuy() * 100);

        System.out.println("\n--- TRADE OUTCOMES ---");

        System.out.println("Profitable: " + profitableTrades);
        System.out.println("Loss-making: " + losingTrades);
        System.out.println("Break-even: " + breakEvenTrades);

        System.out.printf("Win Rate: %.4f%%%n",
                getWinRate() * 100);

        System.out.printf("Loss Rate: %.4f%%%n",
                getLossRate() * 100);

        System.out.printf("Break-even Rate: %.4f%%%n",
                getBreakEvenRate() * 100);

        System.out.println("\n--- PROFIT AND LOSS ---");

        System.out.printf("Total P&L: %.2f%n",
                getTotalProfit());

        System.out.printf("Average BUY P&L: %.6f%n",
                getAverageBuyProfit());

        System.out.printf("Average SELL P&L: %.6f%n",
                getAverageSellProfit());

        System.out.printf("P&L per customer: %.6f%n",
                getAverageProfitPerCustomer());

        System.out.printf("P&L per executed trade: %.6f%n",
                getAverageProfitPerTrade());

        System.out.println("\n========================================");
    }
}

