//import java.util.Random;
//
//public class Main {
//    static int c = 0;
//
//    public static void displayResults(MarketMaker maker) {
//        c++;
//        System.out.println("#" + c);
//        System.out.println("Bid = " + maker.calculateBid());
//        System.out.println("Ask = " + maker.calculateAsk());
//        System.out.println("Spread = " + maker.calculateSpread());
//        System.out.println("Critical Probability = " + maker.calculateCriticalProbability());
//        System.out.println("Informed Trade Profitable = " + maker.isInformedTradeProfitable());
//        System.out.println();
//    }
//
//    public static void main(String[] args) {
//        MarketMaker m1 = new MarketMaker(40, 60, 0.2, 3);
//        MarketMaker m2 = new MarketMaker(40, 60, 0.8, 3);
//        MarketMaker m3 = new MarketMaker(100, 200, 0.4, 5);
//        MarketMaker m5 = new MarketMaker(40, 60, 0.3, 7);
//
//        displayResults(m1);
//        displayResults(m2);
//        displayResults(m3);
//        displayResults(m5);
//
//        Random random = new Random(42);
//
//        Trader t1 = new Trader(true);
//        Trader t2 = new Trader(false);
//
//        System.out.println("\nTEST 1: Deterministic Behaviour");
//        System.out.println(t1.decideAction(60, 48, 52, random));
//        System.out.println(t1.decideAction(40, 48, 52, random));
//        System.out.println(t1.decideAction(50, 48, 52, random));
//        System.out.println(t1.decideAction(48, 48, 52, random));
//        System.out.println(t1.decideAction(52, 48, 52, random));
//
//        System.out.println("\nTEST 2: Random Behaviour");
//
//        int buys = 0;
//        int sells = 0;
//        int abstains = 0;
//        int trials = 1_000_000;
//        for (int i = 0; i < trials; i++) {
//            TradeAction action = t2.decideAction(60, 48, 52, random);
//            if (action == TradeAction.BUY) {
//                buys++;
//            } else if (action == TradeAction.SELL) {
//                sells++;
//            } else if (action == TradeAction.ABSTAIN) {
//                abstains++;
//            }
//        }
//        System.out.println("Buys: " + buys);
//        System.out.println("Sells: " + sells);
//        System.out.println("Abstains: " + abstains);
//
//        System.out.println("\nTEST 3: Asset + Trader");
//        Asset asset = new Asset(40, 60, 0.8);
//        Trader trader = new Trader(true);
//        buys = 0;
//        sells = 0;
//        abstains = 0;
//        for (int i = 0; i < trials; i++) {
//            double value = asset.generateValue(random);
//            TradeAction action = trader.decideAction(value, 48, 52, random);
//            if (action == TradeAction.BUY) {
//                buys++;
//            } else if (action == TradeAction.SELL) {
//                sells++;
//            } else if (action == TradeAction.ABSTAIN) {
//                abstains++;
//            }
//        }
//        System.out.println("Bid = 48, Ask = 52");
//        System.out.println("Buys: " + buys);
//        System.out.println("Sells: " + sells);
//        System.out.println("Abstains: " + abstains);
//
//        buys = 0;
//        sells = 0;
//        abstains = 0;
//
//        for (int i = 0; i < trials; i++) {
//            double value = asset.generateValue(random);
//            TradeAction action = trader.decideAction(value, 40, 60, random);
//            if (action == TradeAction.BUY) {
//                buys++;
//            } else if (action == TradeAction.SELL) {
//                sells++;
//            } else if (action == TradeAction.ABSTAIN) {
//                abstains++;
//            }
//        }
//        System.out.println("\nBid = 40, Ask = 60");
//        System.out.println("Buys: " + buys);
//        System.out.println("Sells: " + sells);
//        System.out.println("Abstains: " + abstains);
//    }
//}
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        Random random = new Random(42);

        Asset asset = new Asset(40, 60, 0.8);

        double bid = 53;
        double ask = 59;
        double informedProbability = 0.3;

        int trials = 1_000_000;

        // Action counters
        int buys = 0;
        int sells = 0;
        int abstains = 0;

        // Customer statistics
        int informedCount = 0;
        int informedBuys = 0;
        int highValueBuys = 0;

        // Profit statistics
        int profitableTrades = 0;
        int losingTrades = 0;
        int breakEvenTrades = 0;

        double totalProfit = 0;
        double buyProfit = 0;
        double sellProfit = 0;

        // Customer objects
        Trader informedTrader = new Trader(true);
        Trader uninformedTrader = new Trader(false);

        // Main simulation loop
        for (int i = 0; i < trials; i++) {

            // Step 1 - Generate asset value
            double value = asset.generateValue(random);

            // Step 2 - Determine customer type
            boolean informed = random.nextDouble() < informedProbability;

            Trader trader;

            if (informed) {
                trader = informedTrader;
                informedCount++;
            } else {
                trader = uninformedTrader;
            }

            // Step 3 - Determine customer action
            TradeAction action = trader.decideAction(value, bid, ask, random);

            // Step 4 - Create trade object
            Trade trade = new Trade(value, bid, ask, action, trader.isInformed());

            // Step 5 - Calculate profit
            double profit = trade.calculateProfit();

            totalProfit += profit;

            // Step 6 - Record action statistics
            switch (trade.getAction()) {

                case BUY -> {
                    buys++;
                    buyProfit += profit;

                    if (trade.isInformed()) {
                        informedBuys++;
                    }

                    if (trade.getTrueValue() == 60) {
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

            // Step 7 - Record trading outcomes
            if (trade.isExecuted()) {

                if (trade.isProfitable()) {
                    profitableTrades++;
                } else if (profit < 0) {
                    losingTrades++;
                } else {
                    breakEvenTrades++;
                }
            }
        }

        // Calculate final statistics
        int executedTrades = buys + sells;

        double buyProbability = (double) buys / trials;

        double sellProbability = (double) sells / trials;

        double abstainProbability = (double) abstains / trials;

        double actualInformedProbability = (double) informedCount / trials;

        double informedGivenBuy = buys > 0? (double) informedBuys / buys : Double.NaN;

        double highGivenBuy = buys > 0 ? (double) highValueBuys / buys : Double.NaN;

        double averageBuyProfit = buys > 0
                ? buyProfit / buys
                : Double.NaN;

        double averageSellProfit = sells > 0
                ? sellProfit / sells
                : Double.NaN;

        double averageProfitPerCustomer =
                totalProfit / trials;

        double averageProfitPerTrade = executedTrades > 0
                ? totalProfit / executedTrades
                : Double.NaN;

        double winRate = executedTrades > 0
                ? (double) profitableTrades / executedTrades
                : Double.NaN;

        // Display results
        System.out.println("========================================");
        System.out.println("       MARKET MAKING SIMULATOR");
        System.out.println("========================================");

        System.out.println("\n--- CONFIGURATION ---");

        System.out.println("Trials: " + trials);
        System.out.println("Bid: " + bid);
        System.out.println("Ask: " + ask);
        System.out.println("Spread: " + (ask - bid));
        System.out.println("Fair Value: "
                + asset.calculateExpectedValue());

        System.out.println("\n--- CUSTOMER STATISTICS ---");

        System.out.println("Informed: " + informedCount);
        System.out.println("Uninformed: "
                + (trials - informedCount));

        System.out.printf("P(I): %.4f%%%n",
                actualInformedProbability * 100);

        System.out.println("\n--- ACTION STATISTICS ---");

        System.out.println("Buys: " + buys);
        System.out.println("Sells: " + sells);
        System.out.println("Abstains: " + abstains);
        System.out.println("Executed trades: " + executedTrades);

        System.out.printf("P(B): %.4f%%%n",
                buyProbability * 100);

        System.out.printf("P(S): %.4f%%%n",
                sellProbability * 100);

        System.out.printf("P(Abstain): %.4f%%%n",
                abstainProbability * 100);

        System.out.println("\n--- CONDITIONAL PROBABILITIES ---");

        System.out.printf("P(I|B): %.4f%%%n",
                informedGivenBuy * 100);

        System.out.printf("P(H|B): %.4f%%%n",
                highGivenBuy * 100);

        System.out.println("\n--- TRADE OUTCOMES ---");

        System.out.println("Profitable: " + profitableTrades);
        System.out.println("Loss-making: " + losingTrades);
        System.out.println("Break-even: " + breakEvenTrades);

        System.out.printf("Win Rate: %.4f%%%n",
                winRate * 100);

        System.out.println("\n--- PROFIT AND LOSS ---");

        System.out.printf("Total P&L: %.2f%n",
                totalProfit);

        System.out.printf("Average BUY P&L: %.6f%n",
                averageBuyProfit);

        System.out.printf("Average SELL P&L: %.6f%n",
                averageSellProfit);

        System.out.printf("P&L per customer: %.6f%n",
                averageProfitPerCustomer);

        System.out.printf("P&L per executed trade: %.6f%n",
                averageProfitPerTrade);

        System.out.println("\n========================================");
    }
}