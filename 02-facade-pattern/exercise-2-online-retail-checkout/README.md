# Exercise 2: Online Retail Checkout Facade

Task: implement `CheckoutFacade` for an e-commerce checkout workflow.

Requirements covered:

- If payment fails, no inventory reservation is made and a failure result is returned.
- If shipping fails, payment is refunded, inventory is released, and a failure result is returned.
- On success, the result includes a tracking number and success message.
- Extension: `TaxCalculator` and `Logger` are added through the facade without changing client code.
- The email total includes tax.

## Run

```bash
javac src/*.java
java -cp src Main
```

