# Exercise 2: Refactor HandleStuff

The original `HandleStuff` routine was split into cohesive routines with clearer names, fewer parameters, validation, and named constants.

## Problems Spotted in the Original Routine

- Bad routine name: `HandleStuff` does not explain the routine's purpose.
- No documentation for parameters, expected ranges, or side effects.
- Poor layout and inconsistent formatting.
- Modifies `inputRec` even though it is named like an input-only value.
- Reads and writes global data such as `corpExpense` and `profit`.
- Does too many unrelated things: initialization, database update, revenue calculation, color/status update, and profit calculation.
- Can divide by zero when `crntQtr` is `0`.
- Uses magic numbers such as `100`, `4.0`, `12`, `2`, and `3`.
- Has unused parameters: `screenX` and `screenY`.
- Treats `prevColor` like a reference-style parameter even though it is not changed.
- Has too many parameters.
- Has missing loops for expense types `2` and `3`.

## Improvements Made

- Split the logic into more than four cohesive routines.
- Added a zero-check for `quarter`.
- Replaced magic numbers with named constants.
- Removed unused `screenX` and `screenY` parameters.
- Fixed missing loops for expense types 2 and 3.
- Avoided writing through global variables from the main routine.
- Used clearer names such as `processQuarterlyData`, `calculateEstimatedRevenue`, and `calculateProfit`.

## Run

```bash
javac src/*.java
java -cp src Main
```
