# Exercise 2: Inheritance Breaks Information Hiding

Task: write a subclass `OverdraftAccount` that allows the balance to go negative up to `-500` and logs each transaction to the console.

This solution keeps `BankAccount` unchanged and shows why the subclass is fragile: it relies directly on the parent class's protected `balance` field.

## Run

```bash
javac src/*.java
java -cp src Main
```

