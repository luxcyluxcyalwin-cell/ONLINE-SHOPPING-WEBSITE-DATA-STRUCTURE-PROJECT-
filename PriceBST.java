import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PriceBST {
    private static class Node { Product value; Node left, right; Node(Product p) { value = p; } }
    private Node root;
    private static int compare(Product a, Product b) {
        int priceCompare = Double.compare(a.getPrice(), b.getPrice());
        return priceCompare != 0 ? priceCompare : Integer.compare(a.getId(), b.getId());
    }
    public void insert(Product p) { if (p != null) root = insert(root, p); }
    private Node insert(Node n, Product p) {
        if (n == null) return new Node(p);
        int c = compare(p, n.value);
        if (c < 0) n.left = insert(n.left, p); else if (c > 0) n.right = insert(n.right, p);
        return n;
    }
    public List<Product> findByPrice(double price) { List<Product> out = new ArrayList<>(); findByPrice(root, price, out); return out; }
    private void findByPrice(Node n, double price, List<Product> out) {
        if (n == null) return;
        findByPrice(n.left, price, out);
        if (Double.compare(n.value.getPrice(), price) == 0) out.add(n.value);
        if (n.value.getPrice() <= price) findByPrice(n.right, price, out);
    }
    public boolean removeById(int id) { List<Product> all = allProducts(); Product target = null; for (Product p : all) if (p.getId() == id) { target = p; break; } if (target == null) return false; root = remove(root, target); return true; }
    private Node remove(Node n, Product p) {
        if (n == null) return null;
        int c = compare(p, n.value);
        if (c < 0) n.left = remove(n.left, p);
        else if (c > 0) n.right = remove(n.right, p);
        else {
            if (n.left == null) return n.right;
            if (n.right == null) return n.left;
            Node successor = min(n.right); n.value = successor.value; n.right = remove(n.right, successor.value);
        }
        return n;
    }
    private Node min(Node n) { while (n.left != null) n = n.left; return n; }
    public List<Product> allProducts() { List<Product> out = new ArrayList<>(); inOrder(root, out); return out; }
    private void inOrder(Node n, List<Product> out) { if (n != null) { inOrder(n.left, out); out.add(n.value); inOrder(n.right, out); } }
    public void displaySortedByPrice() { List<Product> all = allProducts(); if (all.isEmpty()) { System.out.println("Price tree is empty."); return; } for (Product p : all) System.out.println(p); }

    // Search products within an inclusive price range.
    public List<Product> findByPriceRange(
            double minPrice, double maxPrice) {

        List<Product> result = new ArrayList<>();

        if (!Double.isFinite(minPrice)
                || !Double.isFinite(maxPrice)
                || minPrice < 0
                || maxPrice < minPrice) {
            return result;
        }

        findByPriceRange(root, minPrice, maxPrice, result);
        return result;
    }

    // Recursive helper for price-range search.
    private void findByPriceRange(
            Node node,
            double minPrice,
            double maxPrice,
            List<Product> result) {

        if (node == null) {
            return;
        }

        double price = node.value.getPrice();

        if (price >= minPrice) {
            findByPriceRange(
                    node.left, minPrice, maxPrice, result);
        }

        if (price >= minPrice && price <= maxPrice) {
            result.add(node.value);
        }

        if (price <= maxPrice) {
            findByPriceRange(
                    node.right, minPrice, maxPrice, result);
        }
    }
}
