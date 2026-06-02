import java.util.Arrays;

public class QuarterlyResult {
    private final double estimatedRevenue;
    private final int color;
    private final String status;
    private final double[] profit;

    public QuarterlyResult(double estimatedRevenue, int color, String status, double[] profit) {
        this.estimatedRevenue = estimatedRevenue;
        this.color = color;
        this.status = status;
        this.profit = profit;
    }

    public double getEstimatedRevenue() {
        return estimatedRevenue;
    }

    public int getColor() {
        return color;
    }

    public String getStatus() {
        return status;
    }

    public double[] getProfit() {
        return profit;
    }

    @Override
    public String toString() {
        return "QuarterlyResult{" +
                "estimatedRevenue=" + estimatedRevenue +
                ", color=" + color +
                ", status='" + status + '\'' +
                ", profit=" + Arrays.toString(profit) +
                '}';
    }
}

