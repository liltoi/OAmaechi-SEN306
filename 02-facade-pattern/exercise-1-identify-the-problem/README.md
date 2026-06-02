# Exercise 1: Identify the Problem

The original hotel booking client needs a facade because it has to coordinate several subsystem classes directly.

## Three Reasons a Facade Is Needed

1. **High coupling:** the client depends on booking, payment, room, and notification classes directly.
2. **Duplicated workflow logic:** every client that books a hotel must repeat the same sequence of calls.
3. **Harder testing:** client tests must mock or set up every subsystem instead of testing one simple booking entry point.

The `BookingFacade` below gives the client a single `bookRoom(...)` method.

## Run

```bash
javac src/*.java
java -cp src Main
```

