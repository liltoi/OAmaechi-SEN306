import java.util.Arrays;

public class QuarterlyDataProcessor {
    private static final int MONTHS_IN_YEAR = 12;
    private static final int RECORD_LENGTH = 100;
    private static final double QUARTERS_IN_YEAR = 4.0;
    private static final String SUCCESS = "SUCCESS";

    private final double[][] corporateExpense;

    public QuarterlyDataProcessor(double[][] corporateExpense) {
        this.corporateExpense = corporateExpense;
    }

    public QuarterlyResult processQuarterlyData(
            InputRecord inputRecord,
            int quarter,
            EmployeeRecord employeeRecord,
            double yearToDateRevenue,
            int previousColor,
            int expenseType,
            ExpenseData expenseData
    ) {
        validateQuarter(quarter);
        initializeRevenueAndExpense(inputRecord, quarter);
        updateCorporateDatabase(employeeRecord);

        double estimatedRevenue = calculateEstimatedRevenue(yearToDateRevenue, quarter);
        int color = currentColor(previousColor);
        double[] profit = calculateProfit(expenseType, inputRecord.getRevenue(), expenseData);

        return new QuarterlyResult(estimatedRevenue, color, SUCCESS, profit);
    }

    private void validateQuarter(int quarter) {
        if (quarter == 0) {
            throw new IllegalArgumentException("Quarter cannot be zero");
        }
        if (quarter < 0 || quarter >= corporateExpense.length) {
            throw new IllegalArgumentException("Quarter is outside the available data range");
        }
    }

    private void initializeRevenueAndExpense(InputRecord inputRecord, int quarter) {
        inputRecord.clearRevenue();
        double[] sourceExpense = corporateExpense[quarter];
        double[] targetExpense = inputRecord.getExpense();

        Arrays.fill(targetExpense, 0.0);
        System.arraycopy(sourceExpense, 0, targetExpense, 0, Math.min(RECORD_LENGTH, targetExpense.length));
    }

    private void updateCorporateDatabase(EmployeeRecord employeeRecord) {
        System.out.println("Updated corporate database for " + employeeRecord.getEmployeeId());
    }

    private double calculateEstimatedRevenue(double yearToDateRevenue, int quarter) {
        return yearToDateRevenue * QUARTERS_IN_YEAR / quarter;
    }

    private int currentColor(int previousColor) {
        return previousColor;
    }

    private double[] calculateProfit(int expenseType, double[] revenue, ExpenseData expenseData) {
        double[] selectedExpenses = expenseData.expensesForType(expenseType);
        double[] profit = new double[MONTHS_IN_YEAR];

        for (int month = 0; month < MONTHS_IN_YEAR; month++) {
            profit[month] = revenue[month] - selectedExpenses[month];
        }

        return profit;
    }
}

