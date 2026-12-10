
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SearchProductsTest {

    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();

        products.add(new Product(103, "Keyboard", 800, "Electronics"));
        products.add(new Product(101, "Laptop", 45000, "Electronics"));
        products.add(new Product(102, "T-Shirt", 500, "Clothing"));

        SearchProducts search = new SearchProducts();

        // Test 1: Linear Search by name
        System.out.println("=== Linear Search by Name ===");
        List<Product> nameResults =
                search.searchByName(products, "laptop");

        for (Product p : nameResults) {
            System.out.println(p);
        }

        // Test 2: Linear Search by ID
        System.out.println("\n=== Linear Search by ID ===");
        Product linearResult = search.searchById(products, 102);

        System.out.println(linearResult != null
                ? linearResult
                : "Product not found");

        // Sort products by ID before Binary Search
        products.sort(Comparator.comparingInt(Product::getId));

        // Test 3: Binary Search by ID
        System.out.println("\n=== Binary Search by ID ===");
        Product binaryResult = search.binarySearchById(products, 103);

        System.out.println(binaryResult != null
                ? binaryResult
                : "Product not found");

        // Test 4: Search for a missing ID
        System.out.println("\n=== Search Missing Product ===");
        Product missingResult = search.binarySearchById(products, 999);

        System.out.println(missingResult != null
                ? missingResult
                : "Product not found");
    }
}

