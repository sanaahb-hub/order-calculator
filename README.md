# Order Calculator

A general-purpose Java console application for calculating multi-item order subtotals, optional add-ons, a 50% deposit, and the remaining balance with input validation.

## Features
- **Multi-item pricing:** Enter any number of items and their individual prices.
- **Optional add-ons:** Include a per-item add-on fee with quantity capping.
- **Deposit breakdown:** Automatically calculates a 50% deposit and the remaining balance.
- **Input validation:** Safely handles invalid or negative entries and prompts again.
- **Formatted summary:** Prints a clear, itemized order receipt in the console.

## Project Structure
```text
order-calculator/
├── OrderCalculator.java
├── LICENSE
└── README.md
```

## How to Run
1. Clone the repository:
   ```bash
   git clone https://github.com/sanaahb-hub/order-calculator.git
   cd order-calculator
   ```
2. Compile and run:
   ```bash
   javac OrderCalculator.java
   java OrderCalculator
   ```
   *(If the file includes `package order.calculator;`, run `javac -d . OrderCalculator.java` then `java order.calculator.OrderCalculator`.)*

## License
This project is licensed under the [MIT License](LICENSE).
