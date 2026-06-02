import java.util.Arrays;

public class InputRecord {
    private final double[] revenue;
    private final double[] expense;

    public InputRecord(int yearlyMonths) {
        this.revenue = new double[yearlyMonths];
        this.expense = new double[yearlyMonths];
    }

    public double[] getRevenue() {
        return revenue;
    }

    public double[] getExpense() {
        return expense;
    }

    public void setRevenue(double[] values) {
        System.arraycopy(values, 0, revenue, 0, Math.min(values.length, revenue.length));
    }

    public void clearRevenue() {
        Arrays.fill(revenue, 0.0);
    }
}

