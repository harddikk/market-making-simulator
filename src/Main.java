public class Main {
    public static void main(String[] args) {
        Asset asset = new Asset(40, 60, 0.8);
        MarketSimulator simulator = new MarketSimulator(asset, 53, 59, 0.3, 42);
        SimulationResult result = simulator.run(1_000_000);
        result.displayResults();
    }
}