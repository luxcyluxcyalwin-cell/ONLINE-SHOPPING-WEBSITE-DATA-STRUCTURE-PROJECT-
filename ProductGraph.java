
import java.util.*;

public class ProductGraph {

    private final Map<Integer, List<Integer>> graph;
    private final Map<Integer, Product> products;

    public ProductGraph() {
        graph = new LinkedHashMap<>();
        products = new LinkedHashMap<>();
    }

    public void addProduct(Product product) {
        if (product == null) {
            return;
        }

        int id = product.getId();
        products.put(id, product);
        graph.putIfAbsent(id, new ArrayList<>());
    }

    public void addEdge(int id1, int id2) {
        if (id1 == id2
                || !products.containsKey(id1)
                || !products.containsKey(id2)) {
            return;
        }

        graph.putIfAbsent(id1, new ArrayList<>());
        graph.putIfAbsent(id2, new ArrayList<>());

        if (!graph.get(id1).contains(id2)) {
            graph.get(id1).add(id2);
        }

        if (!graph.get(id2).contains(id1)) {
            graph.get(id2).add(id1);
        }
    }

    public void buildCategoryConnections() {
        for (List<Integer> neighbors : graph.values()) {
            neighbors.clear();
        }

        List<Product> list = new ArrayList<>(products.values());

        for (int i = 0; i < list.size(); i++) {
            Product first = list.get(i);

            for (int j = i + 1; j < list.size(); j++) {
                Product second = list.get(j);

                if (first.getCategory() != null
                        && second.getCategory() != null
                        && first.getCategory().equalsIgnoreCase(
                                second.getCategory())) {
                    addEdge(first.getId(), second.getId());
                }
            }
        }
    }

    // Breadth-First Search with a hop limit
    public void bfsRecommendations(int startId, int maxHops) {
        Product start = products.get(startId);

        if (start == null) {
            System.out.println("Product ID not found in graph.");
            return;
        }

        System.out.println("\nBFS recommendations for "
                + start.getName() + " (up to " + maxHops + " hops):");

        Queue<Integer> queue = new LinkedList<>();
        Map<Integer, Integer> distance = new HashMap<>();
        Set<Integer> visited = new HashSet<>();

        queue.offer(startId);
        visited.add(startId);
        distance.put(startId, 0);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            int currentDistance = distance.get(current);

            if (currentDistance >= maxHops) {
                continue;
            }

            for (int neighborId : graph.getOrDefault(
                    current, Collections.emptyList())) {

                if (visited.add(neighborId)) {
                    distance.put(neighborId, currentDistance + 1);
                    queue.offer(neighborId);

                    Product neighbor = products.get(neighborId);
                    if (neighbor != null) {
                        printProduct(neighbor);
                    }
                }
            }
        }
    }

    // Depth-First Search
    public void dfsRecommendations(int startId) {
        Product start = products.get(startId);

        if (start == null) {
            System.out.println("Product ID not found in graph.");
            return;
        }

        System.out.println("\nDFS traversal from " + start.getName() + ":");

        Set<Integer> visited = new HashSet<>();
        dfsVisit(startId, visited);
    }

    private void dfsVisit(int id, Set<Integer> visited) {
        visited.add(id);

        for (int neighborId : graph.getOrDefault(
                id, Collections.emptyList())) {

            if (visited.add(neighborId)) {
                Product neighbor = products.get(neighborId);

                if (neighbor != null) {
                    printProduct(neighbor);
                }

                dfsVisit(neighborId, visited);
            }
        }
    }

    // Display direct connections
    public void displayConnections(int id) {
        Product product = products.get(id);

        if (product == null) {
            System.out.println("Product ID not found in graph.");
            return;
        }

        System.out.println("\nConnections for " + product.getName() + ":");

        List<Integer> neighbors = graph.getOrDefault(
                id, Collections.emptyList());

        if (neighbors.isEmpty()) {
            System.out.println("No connected products.");
            return;
        }

        for (int neighborId : neighbors) {
            Product neighbor = products.get(neighborId);

            if (neighbor != null) {
                printProduct(neighbor);
            }
        }
    }

    // Remove product and all references to it
    public void removeProduct(int id) {
        if (!products.containsKey(id)) {
            System.out.println("Product ID not found in graph.");
            return;
        }

        graph.remove(id);

        for (List<Integer> neighbors : graph.values()) {
            neighbors.remove(Integer.valueOf(id));
        }

        products.remove(id);
        System.out.println("Product removed from recommendation graph.");
    }

    private void printProduct(Product product) {
        System.out.printf(
                "ID: %-4d | %-28s | Rs.%9.2f | %s%n",
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getCategory()
        );
    }
}
