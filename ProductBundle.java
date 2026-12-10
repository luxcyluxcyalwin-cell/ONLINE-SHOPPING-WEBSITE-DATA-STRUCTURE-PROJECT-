
import java.util.ArrayList;
import java.util.List;

public class ProductBundle {

    private static final int MAX_BUNDLES = 20;
    private static final double EPSILON = 0.005;

    private int printed;

    public void findBundles(Product[] products, double target) {

        if (products == null || products.length == 0) {
            System.out.println("Error: No products available.");
            return;
        }

        if (!Double.isFinite(target) || target <= 0) {
            System.out.println(
                "Error: Target price must be greater than zero."
            );
            return;
        }

        printed = 0;

        List<Product> chosen = new ArrayList<>();

        System.out.printf(
            "%nSearching for product bundles costing exactly Rs.%.2f%n",
            target
        );

        backtrack(products, 0, target, 0.0, chosen);

        if (printed == 0) {
            System.out.printf(
                "%nNo exact-price bundle found for Rs.%.2f%n",
                target
            );
            System.out.println(
                "Please try a different target price."
            );
        } else {
            System.out.println("\nTotal bundles found: " + printed);

            if (printed >= MAX_BUNDLES) {
                System.out.println(
                    "Display limit reached. Only the first "
                    + MAX_BUNDLES + " bundles are shown."
                );
            }
        }
    }

    private void backtrack(
            Product[] products,
            int index,
            double target,
            double sum,
            List<Product> chosen) {

        if (printed >= MAX_BUNDLES) {
            return;
        }

        // A valid bundle must contain at least one product.
        if (!chosen.isEmpty()
                && Math.abs(sum - target) < EPSILON) {

            printed++;

            System.out.println("\nBundle " + printed + ":");

            for (Product product : chosen) {
                System.out.println("  " + product);
            }

            System.out.printf(
                "  Bundle total: Rs.%.2f%n",
                sum
            );

            return;
        }

        if (index >= products.length || sum >= target) {
            return;
        }

        // Try each remaining product, one at a time.
        for (int i = index; i < products.length; i++) {

            Product product = products[i];

            if (product == null || product.getPrice() <= 0) {
                continue;
            }

            double newTotal = sum + product.getPrice();

            // Prices are positive, so totals above the target
            // cannot produce an exact match later.
            if (newTotal > target + EPSILON) {
                continue;
            }

            chosen.add(product);

            // Move forward to prevent selecting the same array
            // entry more than once in one bundle.
            backtrack(
                products,
                i + 1,
                target,
                newTotal,
                chosen
            );

            // Backtrack: remove the last selection.
            chosen.remove(chosen.size() - 1);

            if (printed >= MAX_BUNDLES) {
                return;
            }
        }
    }
}
