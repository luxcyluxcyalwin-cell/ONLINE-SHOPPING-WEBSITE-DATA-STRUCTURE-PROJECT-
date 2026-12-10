import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static final ProductLinkedList productList =
            new ProductLinkedList();
    private static final Cart cart = new Cart();
    private static final RecentlyViewedStack recentlyViewed =
            new RecentlyViewedStack();
    private static final OrderQueue orderQueue =
            new OrderQueue();
    private static CategoryBinaryTree categoryTree =
            new CategoryBinaryTree();
    private static final PriceBST priceBST =
            new PriceBST();
    private static final ProductGraph productGraph =
            new ProductGraph();
    private static final SearchProducts searchProducts =
            new SearchProducts();
    private static final SortProducts sortProducts =
            new SortProducts();
    private static final GreedyDiscount greedyDiscount =
            new GreedyDiscount();
    private static final BudgetCart budgetCart =
            new BudgetCart();
    private static final ProductBundle productBundle =
            new ProductBundle();

    private static final List<Product> products =
            new ArrayList<>();

    public static void main(String[] args) {

        loadCatalogue();

        System.out.println(
                "ShopSmart catalogue loaded: "
                        + products.size()
                        + " products across 7 categories."
        );

        while (true) {
            showMainMenu();

            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    productManagementMenu();
                    break;
                case 2:
                    displayProducts(products);
                    break;
                case 3:
                    cartMenu();
                    break;
                case 4:
                    recentlyViewedMenu();
                    break;
                case 5:
                    orderQueueMenu();
                    break;
                case 6:
                    priceSearchMenu();
                    break;
                case 7:
                    categoryTreeMenu();
                    break;
                case 8:
                    searchMenu();
                    break;
                case 9:
                    sortMenu();
                    break;
                case 10:
                    productGraphMenu();
                    break;
                case 11:
                    algorithmsMenu();
                    break;
                case 12:
                    productBundleMenu();
                    break;
                case 13:
                    runExpressionEvaluator();
                    break;
                case 0:
                    System.out.println(
                            "Thank you for using ShopSmart!"
                    );
                    sc.close();
                    return;
                default:
                    System.out.println(
                            "Invalid choice. Enter a number from 0 to 13."
                    );
            }
        }
    }

    // Load the catalogue into the data structures.
    private static void loadCatalogue() {

        for (Product p : ProductCatalog.getAllProducts()) {
            addToStructures(p);
        }

        for (Product p : products) {
            categoryTree.insert(p.getCategory());
            productGraph.addProduct(p);
        }

        // Connect neighbouring products within each category.
        for (int i = 0; i < products.size(); i++) {
            for (int j = i + 1; j < products.size(); j++) {

                if (products.get(i).getCategory().equalsIgnoreCase(
                        products.get(j).getCategory())) {

                    productGraph.addEdge(
                            products.get(i).getId(),
                            products.get(j).getId()
                    );

                    break;
                }
            }
        }
    }

    private static void addToStructures(Product p) {

        if (p != null && !productList.containsId(p.getId())) {
            products.add(p);
            productList.add(p);
            priceBST.insert(p);
        }
    }

    // Main menu.
    private static void showMainMenu() {

        System.out.println(
                "\n===================================================="
        );
        System.out.println(
                "       ONLINE SHOPPING & PRODUCT RECOMMENDATION"
        );
        System.out.println(
                "===================================================="
        );
        System.out.println("1. Product Management (view/add/delete)");
        System.out.println("2. Display All Products (Linked List)");
        System.out.println("3. Shopping Cart");
        System.out.println("4. Recently Viewed Products (Stack)");
        System.out.println("5. Orders (Queue)");
        System.out.println("6. Search Products by Price (BST)");
        System.out.println("7. View/Search Categories (Binary Search Tree)");
        System.out.println("8. Search Products by Name or ID");
        System.out.println("9. Sort Products by Price or Name");
        System.out.println("10. Product Recommendations (BFS/DFS Graph)");
        System.out.println("11. Greedy Discount / DP Budget Cart");
        System.out.println("12. Product Bundle (Backtracking)");
        System.out.println("13. Expression Evaluator (Stack)");
        System.out.println("0. Exit");
        System.out.println(
                "----------------------------------------------------"
        );
    }

    // 1. Product management.
    private static void productManagementMenu() {

        while (true) {
            System.out.println("\n--- Product Management ---");
            System.out.println("1. Display products");
            System.out.println("2. Add product");
            System.out.println("3. Delete product by ID");
            System.out.println("0. Back");

            int choice = readInt("Choose: ");

            if (choice == 0) {
                return;
            }

            if (choice == 1) {

                productList.display();

            } else if (choice == 2) {

                int id = readInt("New product ID: ");

                if (productList.containsId(id)) {
                    System.out.println(
                            "That product ID already exists."
                    );
                    continue;
                }

                String name = readText("Product name: ");

                if (name.isEmpty()) {
                    System.out.println(
                            "Product name cannot be blank."
                    );
                    continue;
                }

                double price = readDouble("Price (Rs.): ");

                if (!Double.isFinite(price) || price < 0) {
                    System.out.println(
                            "Enter a valid non-negative price."
                    );
                    continue;
                }

                String category = readText("Category: ");

                if (category.isEmpty()) {
                    System.out.println(
                            "Category cannot be blank."
                    );
                    continue;
                }

                Product p = new Product(
                        id, name, price, category
                );

                addToStructures(p);
                categoryTree.insert(category);
                productGraph.addProduct(p);

                System.out.println(
                        "Product added to the catalogue, "
                                + "price BST, and product graph."
                );

            } else if (choice == 3) {

                int id = readInt("Product ID to delete: ");

                Product existing = productList.findById(id);

                if (existing == null) {
                    System.out.println("Product ID not found.");
                    continue;
                }

                productList.removeById(id);
                priceBST.removeById(id);
                productGraph.removeProduct(id);
                products.removeIf(p -> p.getId() == id);

                // Rebuild the category tree from the remaining products.
                categoryTree = new CategoryBinaryTree();
                for (Product p : products) {
                    categoryTree.insert(p.getCategory());
                }

                System.out.println("Deleted: " + existing.getName());
                System.out.println("Category tree updated successfully.");

            } else {
                System.out.println("Invalid option.");
            }
        }
    }

    // 2. Display products.
    private static void displayProducts(List<Product> list) {

        if (list == null || list.isEmpty()) {
            System.out.println("No products to display.");
            return;
        }

        System.out.printf(
                "\nShowing %d products%n", list.size()
        );

        System.out.printf(
                "%-6s %-30s %-12s %s%n",
                "ID", "PRODUCT", "PRICE", "CATEGORY"
        );

        System.out.println("-".repeat(82));

        for (Product p : list) {
            System.out.printf(
                    "%-6d %-30s Rs.%-9.2f %s%n",
                    p.getId(),
                    p.getName(),
                    p.getPrice(),
                    p.getCategory()
            );
        }
    }

    // 3. Shopping cart.
    private static void cartMenu() {

        while (true) {
            System.out.println("\n--- Shopping Cart ---");
            System.out.println("1. Display cart");
            System.out.println("2. Add product");
            System.out.println("3. Remove product");
            System.out.println("4. Place order");
            System.out.println("0. Back");

            int choice = readInt("Choose: ");

            if (choice == 0) {
                return;
            }

            switch (choice) {
                case 1:
                    cart.displayCart();
                    break;

                case 2: {
                    int id = readInt("Product ID: ");

                    Product p = productList.findById(id);

                    if (p == null) {
                        System.out.println("Product not found.");
                        break;
                    }

                    recentlyViewed.push(p);

                    int quantity = readInt("Quantity: ");

                    if (quantity <= 0) {
                        System.out.println(
                                "Quantity must be greater than 0."
                        );
                    } else {
                        cart.addProduct(p, quantity);
                    }
                    break;
                }

                case 3: {
                    int id = readInt("Product ID to remove: ");

                    System.out.println(
                            cart.removeProduct(id)
                                    ? "Product removed from cart."
                                    : "That product is not in the cart."
                    );
                    break;
                }

                case 4:
                    orderQueue.placeOrder(cart);
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // 4. Recently viewed products using Stack.
    private static void recentlyViewedMenu() {

        while (true) {
            System.out.println("\n--- Recently Viewed Stack ---");
            System.out.println("1. Display recent products");
            System.out.println("2. View a product by ID");
            System.out.println("3. Pop newest item");
            System.out.println("0. Back");

            int choice = readInt("Choose: ");

            if (choice == 0) {
                return;
            }

            if (choice == 1) {

                recentlyViewed.display();

            } else if (choice == 2) {

                int id = readInt("Product ID: ");
                Product p = productList.findById(id);

                if (p == null) {
                    System.out.println("Product not found.");
                } else {
                    recentlyViewed.push(p);
                    System.out.println("Viewed: " + p.getName());
                }

            } else if (choice == 3) {

                recentlyViewed.pop();

            } else {
                System.out.println("Invalid option.");
            }
        }
    }

    // 5. Orders using Queue.
    private static void orderQueueMenu() {

        while (true) {
            System.out.println("\n--- Order Queue ---");
            System.out.println("1. Display pending orders");
            System.out.println("2. Process next order");
            System.out.println("0. Back");

            int choice = readInt("Choose: ");

            if (choice == 0) {
                return;
            }

            if (choice == 1) {
                orderQueue.displayOrders();
            } else if (choice == 2) {
                orderQueue.processNextOrder();
            } else {
                System.out.println("Invalid option.");
            }
        }
    }

    // 6. Exact-price and price-range searches using the Price BST.
    private static void priceSearchMenu() {

        while (true) {
            System.out.println("\n--- Price Search (BST) ---");
            System.out.println("1. Search exact price");
            System.out.println("2. Search price range");
            System.out.println("0. Back");

            int choice = readInt("Choose: ");

            switch (choice) {

                case 1: {
                    double price = readDouble(
                            "Enter exact price (Rs.): "
                    );

                    if (!Double.isFinite(price) || price < 0) {
                        System.out.println(
                                "Enter a valid non-negative price."
                        );
                        break;
                    }

                    List<Product> matches =
                            priceBST.findByPrice(price);

                    if (matches.isEmpty()) {
                        System.out.println("No products found.");
                    } else {
                        System.out.println("Products found:");

                        for (Product p : matches) {
                            System.out.println(p);
                        }

                        System.out.println(
                                "Total matching products: "
                                        + matches.size()
                        );
                    }

                    break;
                }

                case 2: {
                    double minPrice = readDouble(
                            "Enter minimum price (Rs.): "
                    );

                    double maxPrice = readDouble(
                            "Enter maximum price (Rs.): "
                    );

                    if (!Double.isFinite(minPrice)
                            || !Double.isFinite(maxPrice)
                            || minPrice < 0
                            || maxPrice < minPrice) {
                        System.out.println(
                                "Invalid price range."
                        );
                        break;
                    }

                    List<Product> matches =
                            priceBST.findByPriceRange(
                                    minPrice, maxPrice
                            );

                    if (matches.isEmpty()) {
                        System.out.println(
                                "No products found in this price range."
                        );
                    } else {
                        System.out.printf(
                                "Products priced from Rs.%.2f "
                                        + "to Rs.%.2f:%n",
                                minPrice, maxPrice
                        );

                        for (Product p : matches) {
                            System.out.println(p);
                        }

                        System.out.println(
                                "Total matching products: "
                                        + matches.size()
                        );
                    }

                    break;
                }

                case 0:
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // 7. Category tree with Inorder, Preorder and Postorder.
    private static void categoryTreeMenu() {

        while (true) {
            System.out.println(
                    "\n--- Category Binary Search Tree ---"
            );

            System.out.println(
                    "1. Inorder traversal (alphabetical)"
            );
            System.out.println("2. Search a category");
            System.out.println("3. Preorder traversal");
            System.out.println("4. Postorder traversal");
            System.out.println("0. Back");

            int choice = readInt("Choose: ");

            switch (choice) {
                case 1:
                    categoryTree.displayInOrder();
                    break;

                case 2: {
                    String category = readText("Category name: ");

                    System.out.println(
                            categoryTree.contains(category)
                                    ? "Category exists in the tree."
                                    : "Category not found in the tree."
                    );
                    break;
                }

                case 3:
                    categoryTree.displayPreOrder();
                    break;

                case 4:
                    categoryTree.displayPostOrder();
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // 8. Product search by name/category or ID.
    private static void searchMenu() {

        System.out.println("\n--- Product Search ---");
        System.out.println("1. Search by name/category");
        System.out.println("2. Search by ID");

        int choice = readInt("Choose: ");

        if (choice == 1) {

            String query = readText(
                    "Enter product name or category: "
            );

            List<Product> result =
                    searchProducts.searchByName(
                            products, query
                    );

            if (result.isEmpty()) {
                System.out.println(
                        "No matching products found."
                );
            } else {
                displayProducts(result);
            }

        } else if (choice == 2) {

            int id = readInt("Enter product ID: ");

            Product p = searchProducts.searchById(
                    products, id
            );

            if (p == null) {
                System.out.println("Product not found.");
            } else {
                recentlyViewed.push(p);
                System.out.println(p);
            }

        } else {
            System.out.println("Invalid option.");
        }
    }

    // 9. Sorting products by price or name.
    private static void sortMenu() {

        System.out.println("\n--- Sort Products ---");
        System.out.println("1. Price: low to high");
        System.out.println("2. Name: A to Z");

        int choice = readInt("Choose: ");

        if (choice == 1) {
            displayProducts(
                    sortProducts.sortByPrice(products)
            );
        } else if (choice == 2) {
            displayProducts(
                    sortProducts.sortByName(products)
            );
        } else {
            System.out.println("Invalid option.");
        }
    }

    // 10. Product recommendations using BFS and DFS.
    private static void productGraphMenu() {

        int id = readInt(
                "Enter a product ID for similar-product recommendations: "
        );

        Product p = productList.findById(id);

        if (p == null) {
            System.out.println("Product not found.");
            return;
        }

        recentlyViewed.push(p);

        // Breadth-First Search: recommendations within 5 hops.
        productGraph.bfsRecommendations(id, 5);

        // Depth-First Search: graph traversal.
        productGraph.dfsRecommendations(id);
    }

    // 11. Discount and Dynamic Programming budget cart.
    private static void algorithmsMenu() {

        while (true) {
            System.out.println("\n--- Greedy Algorithms ---");
            System.out.println(
                    "1. Calculate discount for an amount"
            );
            System.out.println(
                    "2. Choose demo products within a budget (DP)"
            );
            System.out.println("0. Back");

            int choice = readInt("Choose: ");

            if (choice == 0) {
                return;
            }

            if (choice == 1) {

                double amount = readDouble(
                        "Enter subtotal (Rs.): "
                );

                if (!Double.isFinite(amount) || amount < 0) {
                    System.out.println(
                            "Enter a valid non-negative subtotal."
                    );
                } else {
                    greedyDiscount.showDiscount(amount);
                }

            } else if (choice == 2) {

                double budget = readDouble(
                        "Enter budget (Rs.): "
                );

                if (!Double.isFinite(budget) || budget < 0) {
                    System.out.println(
                            "Enter a valid non-negative budget."
                    );
                } else {
                    budgetCart.displayBudgetCart(
                            createAlgorithmProducts(),
                            budget
                    );
                }

            } else {
                System.out.println("Invalid option.");
            }
        }
    }

    // 12. Product bundle generation using Backtracking.
    private static void productBundleMenu() {

        int target = readInt(
                "Enter target bundle price (Rs.): "
        );

        if (target <= 0) {
            System.out.println(
                    "Target price must be greater than 0."
            );
            return;
        }

        productBundle.findBundles(
                createAlgorithmProducts(),
                target
        );
    }

    // Demo products for Budget Cart and Bundle algorithms.
    private static Product[] createAlgorithmProducts() {

        return new Product[] {
                new Product(
                        901, "Laptop", 55000, "Electronics"
                ),
                new Product(
                        902, "Phone", 30000, "Electronics"
                ),
                new Product(
                        903, "Headphones", 8000, "Electronics"
                ),
                new Product(
                        904, "Keyboard", 2500, "Electronics"
                ),
                new Product(
                        905, "Mouse", 1200, "Electronics"
                )
        };
    }

    // 13. Evaluate arithmetic expressions using stacks.
    private static void runExpressionEvaluator() {

        ExpressionEvaluator evaluator = new ExpressionEvaluator();

        System.out.println("\n--- Expression Evaluator (Stack) ---");
        System.out.println("Supported operators: +  -  *  /  % and parentheses");
        System.out.println("Example: (10+5)*2");

        String expression = readText("Enter an expression: ");

        try {
            double result = evaluator.evaluate(expression);
            System.out.println("Result: " + result);
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Safely read integer input.
    private static int readInt(String prompt) {

        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(
                        "Please enter a whole number, such as 1 or 101."
                );
            }
        }
    }

    // Safely read decimal input.
    private static double readDouble(String prompt) {

        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();

            try {
                double value = Double.parseDouble(input);

                if (!Double.isFinite(value)) {
                    System.out.println(
                            "Please enter a valid finite number."
                    );
                    continue;
                }

                return value;

            } catch (NumberFormatException e) {
                System.out.println(
                        "Please enter a number, such as 999 or 2500.50."
                );
            }
        }
    }

    // Safely read text input.
    private static String readText(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }
}