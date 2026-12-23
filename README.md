# Market Making Simulator

A Monte Carlo simulation of a simplified financial market,
implemented in Java 21.

The project explores how asymmetric information, informed trading
and bid-ask pricing influence the profitability of a market maker.

## Features

- Stochastic asset valuation
- Informed and uninformed trader modelling
- Bid-ask pricing
- Trade execution and abstention logic
- Profit and loss calculation
- Empirical conditional probability estimation
- Reproducible Monte Carlo simulations

## Mathematical Concepts

- Bayesian inference
- Conditional probability
- Conditional expectation
- Adverse selection
- Law of Large Numbers
- Monte Carlo simulation

## Experimental Results

Each experiment consists of 1,000,000 customer arrivals using
a fixed random seed of 42.

### Configuration

| Parameter | Value |
|---|---:|
| Low asset value | 40 |
| High asset value | 60 |
| Probability of high value | 80% |
| Informed trader probability | 30% |

### Theoretical vs Simulated Profit

| Bid | Ask | Expected P&L per customer | Simulated P&L per customer |
|---:|---:|---:|---:|
| 48.0000 | 52.0000 | -1.0000 | -1.001740 |
| 53.6585 | 57.6271 | 0.0000 | -0.005442 |
| 53.0000 | 59.0000 | +1.0800 | +1.074324 |

The break-even quotes are displayed to four decimal places.

### Key Observation

All three pricing strategies produced an identical simulated
win rate of 34.9913%, despite substantially different profitability.

This demonstrates the importance of accounting for both the
frequency and magnitude of trading gains and losses.

## Model Assumptions

- Independent asset valuations across customer arrivals.
- Informed traders know the underlying asset value.
- Informed traders execute only strictly profitable trades.
- Uninformed traders randomly buy or sell with equal probability,
  independently of quoted prices.
- No transaction costs or inventory constraints.

## Running the Project

Requires JDK 21.

From PowerShell in the repository root:

    javac -d out src/*.java
    java -cp out Main

## Roadmap

- [x] Asset price generation
- [x] Trader decision modelling
- [x] Trade execution and P&L calculation
- [x] Monte Carlo simulation
- [x] Experimental verification of theoretical predictions
- [ ] Reusable simulation engine
- [ ] Generalised pricing model
- [ ] Statistical analysis and confidence intervals
- [ ] Inventory risk modelling
- [ ] Dynamic pricing strategies
- [ ] Data visualisation
- [ ] Automated testing

## Status

Under active development.

This project is an educational exploration of market
microstructure using a simplified probabilistic model.
