# Reflection

## How I achieved functional cohesion

I split the original routine into small routines with one clear purpose:

- `validateCustomer` checks customer data.
- `validateOrders` checks order values and count.
- `orderTotal` calculates the sum of the orders.
- `discountRate` determines the customer's discount.
- `totalAfterDiscount` applies the discount.
- `buildCustomerMessage` creates the output message.
- `sendEmail` handles email sending.

Each routine now has a specific job instead of mixing validation, calculation, formatting, printing, emailing, and assignment in one place.

## Parameter passing issues

The original routine assigned `d = total`, but Java passes primitive values by value. That assignment only changed the local copy of `d`, so the caller's variable would not be updated.

The refactored version returns a `CustomerSummary` object containing the total and message. This makes the output explicit and avoids relying on parameter side effects.

## If the language used pass-by-value-result

If Java used pass-by-value-result, `d` would be copied into the routine at the start and copied back to the caller when the routine ended. In that case, assigning `d = total` would update the caller's variable at routine exit. Java does not work that way, so returning the value is clearer and safer.

