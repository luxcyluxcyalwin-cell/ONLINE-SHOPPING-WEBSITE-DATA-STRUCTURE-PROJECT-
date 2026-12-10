import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BudgetCart {

    // Maximum budget supported by this DP implementation.
    private static final int MAX_BUDGET = 100000;

    /*
     * 0/1 Knapsack using Dynamic Programming.
     *
     * Each product can be selected at most once.
     * Product price is used as both its cost and value
     * because Product currently has no separate value field.
     */
    public List<Product> chooseWithinBudget(
            Product[] products, double budget) {

        List<Product> chosen = new ArrayList<>();

        if (products == null
                || products.length == 0
                || budget < 0
                || Double.isNaN(budget)
                || Double.isInfinite(budget)
                || budget > MAX_BUDGET) {

            return chosen;
        }

        // The demo products have whole-rupee prices.
        int capacity = (int) Math.floor(budget);

        List<Product> validProducts = new ArrayList<>();

        for (Product p : products) {

            if (p != null
                    && Double.isFinite(p.getPrice())
                    && p.getPrice() >= 0) {

                validProducts.add(p);
            }
        }

        int n = validProducts.size();

        if (n == 0 || capacity == 0) {
            return chosen;
        }

        int[] weights = new int[n];

        for (int i = 0; i < n; i++) {
            weights[i] = (int) Math.ceil(
                    validProducts.get(i).getPrice()
            );
        }

        /*
         * dp[i][b] = maximum total price obtainable
         * using the first i products within budget b.
         */
        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {

            int weight = weights[i - 1];

            for (int b = 0; b <= capacity; b++) {

                // Option 1: do not select this product.
                dp[i][b] = dp[i - 1][b];

                // Option 2: select this product once.
                if (weight <= b) {

                    int include =
                            dp[i - 1][b - weight] + weight;

                    dp[i][b] = Math.max(
                            dp[i][b],
                            include
                    );
                }
            }
        }

        // Reconstruct the selected products.
        int remainingBudget = capacity;

        for (int i = n; i > 0; i--) {

            if (dp[i][remainingBudget]
                    != dp[i - 1][remainingBudget]) {

                chosen.add(validProducts.get(i - 1));

                remainingBudget -= weights[i - 1];
            }
        }

        // Present products in their original input order.
        Collections.reverse(chosen);

        return chosen;
    }

    // Display the DP-selected products and remaining budget.
    public void displayBudgetCart(
            Product[] products, double budget) {

        if (budget < 0
                || Double.isNaN(budget)
                || Double.isInfinite(budget)) {

            System.out.println(
                    "Enter a valid non-negative budget."
            );

            return;
        }

        if (budget > MAX_BUDGET) {

            System.out.println(
                    "For this DP implementation, "
                    + "enter a budget no greater than Rs.100000."
            );

            return;
        }

        List<Product> chosen =
                chooseWithinBudget(products, budget);

        double total = 0;

        System.out.printf("Budget: Rs.%.2f%n", budget);

        if (chosen.isEmpty()) {

            System.out.println(
                    "No products fit within this budget."
            );

        } else {

            for (Product p : chosen) {

                System.out.println(p);
                total += p.getPrice();
            }
        }

        System.out.printf(
                "Selected total: Rs.%.2f | Remaining: Rs.%.2f%n",
                total,
                budget - total
        );
    }
}