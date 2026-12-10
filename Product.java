public class Product {
    private int id;
    private String name;
    private double price;
    private String category;

    public Product(int id, String name, double price) {
        this(id, name, price, "General");
    }

    public Product(int id, String name, double price, String category) {
        this.id = id;
        this.name = name == null ? "" : name.trim();
        this.price = price;
        this.category = category == null || category.trim().isEmpty() ? "General" : category.trim();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name == null ? "" : name.trim(); }
    public void setPrice(double price) { this.price = price; }
    public void setCategory(String category) { this.category = category == null ? "General" : category.trim(); }

    @Override
    public String toString() {
        return String.format("ID: %-4d | %-28s | Rs.%10.2f | %s", id, name, price, category);
    }
}
