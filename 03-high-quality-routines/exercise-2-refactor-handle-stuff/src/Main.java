public class Main {
    public static void main(String[] args) {
        double[][] corporateExpense = new double[5][100];
        for (int i = 0; i < corporateExpense[2].length; i++) {
            corporateExpense[2][i] = 25.0;
        }

        InputRecord inputRecord = new InputRecord(100);
        inputRecord.setRevenue(new double[] {
                120, 140, 160, 180, 200, 220,
                240, 260, 280, 300, 320, 340
        });

        ExpenseData expenseData = new ExpenseData(
                new double[] {10, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22},
                new double[] {20, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32},
                new double[] {30, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42}
        );

        QuarterlyDataProcessor processor = new QuarterlyDataProcessor(corporateExpense);
        QuarterlyResult result = processor.processQuarterlyData(
                inputRecord,
                2,
                new EmployeeRecord("EMP-100"),
                5000,
                7,
                2,
                expenseData
        );

        System.out.println(result);
    }
}

