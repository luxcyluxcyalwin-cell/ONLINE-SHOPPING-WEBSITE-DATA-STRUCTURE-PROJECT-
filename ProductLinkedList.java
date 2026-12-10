public class ProductLinkedList {
    private static class Node {
        Product data;
        Node next;
        Node(Product data) { this.data = data; }
    }
    private Node head;
    private int size;

    public void add(Product product) {
        if (product == null || containsId(product.getId())) return;
        Node n = new Node(product);
        if (head == null) head = n;
        else {
            Node cur = head;
            while (cur.next != null) cur = cur.next;
            cur.next = n;
        }
        size++;
    }

    public boolean containsId(int id) {
        Node cur = head;
        while (cur != null) { if (cur.data.getId() == id) return true; cur = cur.next; }
        return false;
    }

    public Product findById(int id) {
        Node cur = head;
        while (cur != null) { if (cur.data.getId() == id) return cur.data; cur = cur.next; }
        return null;
    }

    public boolean removeById(int id) {
        Node prev = null, cur = head;
        while (cur != null) {
            if (cur.data.getId() == id) {
                if (prev == null) head = cur.next; else prev.next = cur.next;
                size--; return true;
            }
            prev = cur; cur = cur.next;
        }
        return false;
    }

    public int size() { return size; }

    public void display() {
        if (head == null) { System.out.println("No products available."); return; }
        System.out.printf("%-6s %-30s %-13s %s%n", "ID", "PRODUCT", "PRICE", "CATEGORY");
        System.out.println("-".repeat(76));
        Node cur = head;
        while (cur != null) {
            Product p = cur.data;
            System.out.printf("%-6d %-30s Rs.%-12.2f %s%n", p.getId(), p.getName(), p.getPrice(), p.getCategory());
            cur = cur.next;
        }
    }
}
