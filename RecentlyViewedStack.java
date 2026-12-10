import java.util.ArrayDeque;
import java.util.Deque;

public class RecentlyViewedStack {
    private final Deque<Product> stack = new ArrayDeque<>();
    private final int capacity;
    public RecentlyViewedStack() { this(10); }
    public RecentlyViewedStack(int capacity) { this.capacity = Math.max(1, capacity); }
    public void push(Product p) {
        if (p == null) return;
        stack.removeIf(x -> x.getId() == p.getId());
        stack.push(p);
        while (stack.size() > capacity) stack.removeLast();
    }
    public Product pop() { return stack.isEmpty() ? null : stack.pop(); }
    public Product peek() { return stack.peek(); }
    public boolean isEmpty() { return stack.isEmpty(); }
    public void display() {
        if (stack.isEmpty()) { System.out.println("No recently viewed products."); return; }
        System.out.println("Recently viewed (newest first):");
        for (Product p : stack) System.out.println(p);
    }
}
