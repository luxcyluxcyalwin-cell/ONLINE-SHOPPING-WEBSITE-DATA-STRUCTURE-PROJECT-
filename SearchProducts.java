
import java.util.ArrayList;
import java.util.List;

public class SearchProducts {

    // Linear Search: Search products by name or category
    public List<Product> searchByName(List<Product> products, String query) {
        List<Product> result = new ArrayList<>();

        if (products == null || query == null) {
            return result;
        }

        String q = query.trim().toLowerCase();

        if (q.isEmpty()) {
            return result;
        }

        for (Product p : products) {
            if (p == null || p.getName() == null || p.getCategory() == null) {
                continue;
            }

            if (p.getName().toLowerCase().contains(q)
                    || p.getCategory().toLowerCase().contains(q)) {
                result.add(p);
            }
        }

        return result;
    }

    // Linear Search: Search product by ID
    public Product searchById(List<Product> products, int id) {
        if (products == null) {
            return null;
        }

        for (Product p : products) {
            if (p != null && p.getId() == id) {
                return p;
            }
        }

        return null;
    }

    // Binary Search: Search product by ID
    // IMPORTANT: Products must be sorted by ID in ascending order.
    public Product binarySearchById(List<Product> products, int id) {
        if (products == null || products.isEmpty()) {
            return null;
        }

        int low = 0;
        int high = products.size() - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            Product product = products.get(mid);

            if (product == null) {
                // Binary Search requires a valid, sorted product list.
                throw new IllegalArgumentException(
                    "Product list must not contain null elements."
                );
            }

            int currentId = product.getId();

            if (currentId == id) {
                return product;
            } else if (currentId < id) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return null;
    }
}
