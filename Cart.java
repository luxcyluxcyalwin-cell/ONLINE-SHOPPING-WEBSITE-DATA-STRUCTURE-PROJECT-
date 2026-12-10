import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {
    private final Map<Integer, CartLine> lines = new LinkedHashMap<>();
    private static class CartLine {
        Product product; int quantity;
        CartLine(Product product, int quantity) { this.product = product; this.quantity = quantity; }
    }

    public void addProduct(Product product) { addProduct(product, 1); }
    public void addProduct(Product product, int quantity) {
        if (product == null || quantity < 1) { System.out.println("Invalid product or quantity."); return; }
        CartLine line = lines.get(product.getId());
        if (line == null) lines.put(product.getId(), new CartLine(product, quantity));
        else line.quantity += quantity;
        System.out.println(product.getName() + " added to cart.");
    }
    public boolean removeProduct(int id) { return lines.remove(id) != null; }
    public boolean isEmpty() { return lines.isEmpty(); }
    public double getTotal() { double total = 0; for (CartLine l : lines.values()) total += l.product.getPrice() * l.quantity; return total; }
    public int getItemCount() { int n = 0; for (CartLine l : lines.values()) n += l.quantity; return n; }
    public void clear() { lines.clear(); }
    public void displayCart() {
        if (isEmpty()) { System.out.println("Your cart is empty."); return; }
        System.out.printf("%-6s %-28s %-10s %-8s %s%n", "ID", "PRODUCT", "PRICE", "QTY", "SUBTOTAL");
        System.out.println("-".repeat(76));
        for (CartLine l : lines.values())
            System.out.printf("%-6d %-28s Rs.%-9.2f %-8d Rs.%.2f%n", l.product.getId(), l.product.getName(), l.product.getPrice(), l.quantity, l.product.getPrice() * l.quantity);
        System.out.printf("Cart items: %d | Total: Rs.%.2f%n", getItemCount(), getTotal());
    }
}
