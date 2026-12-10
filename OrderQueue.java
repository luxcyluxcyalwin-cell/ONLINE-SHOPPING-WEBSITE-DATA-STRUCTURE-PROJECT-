
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class OrderQueue {

    private final Queue<String> orders = new LinkedList<>();

    private static final Path COUNTER_FILE =
            Paths.get("order_id_counter.txt");

    private static final Path ORDERS_FILE =
            Paths.get("pending_orders.txt");

    private int nextId = 1002;
    private boolean counterReady = true;

    public OrderQueue() {
        loadNextId();
        loadPendingOrders();
    }

    private void loadNextId() {
        if (!Files.exists(COUNTER_FILE)) {
            nextId = 1002;
            return;
        }

        try {
            String value = new String(
                    Files.readAllBytes(COUNTER_FILE),
                    StandardCharsets.UTF_8
            ).trim();

            int savedId = Integer.parseInt(value);

            if (savedId < 1002 || savedId == Integer.MAX_VALUE) {
                throw new NumberFormatException("Invalid counter");
            }

            nextId = savedId;

        } catch (IOException | NumberFormatException e) {
            counterReady = false;
            System.out.println(
                    "Warning: Could not load order ID counter."
            );
        }
    }

    private void loadPendingOrders() {
        if (!Files.exists(ORDERS_FILE)) {
            return;
        }

        try {
            List<String> savedOrders = Files.readAllLines(
                    ORDERS_FILE, StandardCharsets.UTF_8
            );

            for (String order : savedOrders) {
                if (order != null && !order.trim().isEmpty()) {
                    orders.offer(order);
                }
            }

        } catch (IOException e) {
            System.out.println(
                    "Warning: Could not load pending orders."
            );
        }
    }

    private boolean saveCounter(int id) {
        try {
            Files.write(
                    COUNTER_FILE,
                    String.valueOf(id).getBytes(
                            StandardCharsets.UTF_8
                    )
            );
            return true;

        } catch (IOException e) {
            System.out.println(
                    "Could not save order ID counter. Order not placed."
            );
            return false;
        }
    }

    private boolean savePendingOrders() {
        try {
            Files.write(
                    ORDERS_FILE,
                    orders,
                    StandardCharsets.UTF_8
            );
            return true;

        } catch (IOException e) {
            System.out.println(
                    "Warning: Could not save pending orders."
            );
            return false;
        }
    }

    public String placeOrder(Cart cart) {
        if (cart == null || cart.isEmpty()) {
            System.out.println("Cannot place an order: cart is empty.");
            return null;
        }

        if (!counterReady) {
            System.out.println(
                    "Cannot place order: order ID counter is unavailable."
            );
            return null;
        }

        if (nextId >= Integer.MAX_VALUE - 1) {
            System.out.println("Order ID limit reached.");
            return null;
        }

        int currentId = nextId;

        if (!saveCounter(currentId + 1)) {
            return null;
        }

        String order = "ORD" + currentId
                + " | Items: " + cart.getItemCount()
                + " | Total: Rs."
                + String.format("%.2f", cart.getTotal());

        orders.offer(order);

        if (!savePendingOrders()) {
            orders.remove(order);
            return null;
        }

        nextId = currentId + 1;
        cart.clear();

        System.out.println("Order placed successfully: " + order);
        return order;
    }

    public String processNextOrder() {
        String order = orders.peek();

        if (order == null) {
            System.out.println("No pending orders.");
            return null;
        }

        orders.poll();
        savePendingOrders();

        System.out.println("Processing " + order);
        return order;
    }

    public void displayOrders() {
        if (orders.isEmpty()) {
            System.out.println("No pending orders in the queue.");
            return;
        }

        System.out.println("Pending orders (FIFO order):");

        for (String order : orders) {
            System.out.println(order);
        }
    }

    public boolean isEmpty() {
        return orders.isEmpty();
    }
}
