public class ExpenseData {
    private final double[] type1;
    private final double[] type2;
    private final double[] type3;

    public ExpenseData(double[] type1, double[] type2, double[] type3) {
        this.type1 = type1;
        this.type2 = type2;
        this.type3 = type3;
    }

    public double[] expensesForType(int expenseType) {
        if (expenseType == 1) {
            return type1;
        }
        if (expenseType == 2) {
            return type2;
        }
        if (expenseType == 3) {
            return type3;
        }
        throw new IllegalArgumentException("Expense type must be 1, 2, or 3");
    }
}

