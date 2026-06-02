# Project: Refactor processCustomer

The original routine:

```java
void processCustomer(String n, String a, double d, int t, String e, boolean g,
                     double[] orders, int x) {
    double sum = 0;
    for (int i = 0; i < x; i++) sum += orders[i];
    double disc = 0;
    if (t == 1) disc = 0.1;
    else if (t == 2) disc = 0.2;
    double total = sum - sum * disc;
    String msg = "Hello " + n + " of " + a + ", your total is " + total;
    if (g) msg += " (VIP)";
    System.out.println(msg);
    if (e != null) sendEmail(e, msg);
    d = total;
}
```

The refactor creates a `Customer` class, validates input, returns the calculated total instead of trying to update a primitive parameter, and separates the work into cohesive routines.

## Run

```bash
javac src/*.java
java -cp src Main
```

