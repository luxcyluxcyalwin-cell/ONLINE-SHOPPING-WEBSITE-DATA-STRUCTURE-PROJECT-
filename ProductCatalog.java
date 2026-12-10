import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ProductCatalog {
    private static final List<Product> PRODUCTS = new ArrayList<>();
    private ProductCatalog() { }

    static {
        addCategory("Electronics", 101, 999, new String[]{
            "Laptop", "Wireless Headphones", "Smart Watch", "Wireless Mouse", "Mechanical Keyboard", "Power Bank", "USB-C Charger", "Laptop Stand", "Webcam", "Gaming Controller", "Portable SSD", "Wireless Earbuds", "LED Desk Lamp", "Tablet", "Computer Monitor", "Phone Tripod", "USB Hub", "Smart Home Camera"});
        addCategory("Clothes", 201, 499, new String[]{
            "Men's Casual Shirt", "Women's Kurti", "Men's T-Shirt", "Women's Summer Dress", "Denim Jeans", "Cotton Saree", "Hooded Sweatshirt", "Formal Trousers", "Summer Top", "Traditional Suit", "Winter Jacket", "Printed Shirt", "Casual Shorts", "Long Skirt", "Sports T-Shirt", "Cotton Nightwear", "Party Wear Dress", "Classic Blazer"});
        addCategory("Fancy", 301, 199, new String[]{
            "Fashion Necklace", "Elegant Earrings", "Ladies Bracelet", "Fashion Ring", "Decorative Hair Clip", "Fashion Pendant", "Pearl Earrings", "Designer Handbag", "Fashion Sunglasses", "Wrist Watch", "Jewellery Set", "Hair Band", "Decorative Brooch", "Fashion Anklet", "Clutch Purse", "Charm Bracelet", "Party Hair Pin", "Pendant Set"});
        addCategory("Slippers", 401, 249, new String[]{
            "Men's House Slippers", "Women's Soft Slippers", "Bathroom Slippers", "Flip Flops", "Memory Foam Slippers", "Beach Slippers", "Printed Slippers", "Comfort Slippers", "Indoor Slippers", "Rubber Slippers", "Leather Slippers", "Lightweight Slippers", "Open-Toe Slippers", "Non-Slip Slippers", "Daily Wear Slippers", "Cushioned Slippers", "Summer Slippers", "Classic Flip Flops"});
        addCategory("Shoes", 501, 799, new String[]{
            "Running Shoes", "Casual Sneakers", "Formal Shoes", "Sports Shoes", "Walking Shoes", "Training Shoes", "Canvas Shoes", "Leather Loafers", "Hiking Shoes", "Basketball Shoes", "Tennis Shoes", "Classic Lace-Ups", "Slip-On Sneakers", "Trail Running Shoes", "Gym Shoes", "School Shoes", "Fashion Sneakers", "Lightweight Trainers"});
        addCategory("Home Decoration", 601, 299, new String[]{
            "Decorative Table Lamp", "Wall Art Print", "Ceramic Flower Vase", "Decorative Cushion", "Wall Clock", "Artificial Plant", "Photo Frame", "Decorative Mirror", "Scented Candle Set", "Table Centrepiece", "Decorative Basket", "Fairy Lights", "Ceramic Planter", "Wall Hanging", "Decorative Tray", "Table Runner", "Indoor Flower Pot", "Decorative Figurine"});
        addCategory("Sports", 701, 399, new String[]{
            "Football", "Cricket Bat", "Basketball", "Badminton Racket", "Tennis Ball Set", "Skipping Rope", "Yoga Mat", "Dumbbell Set", "Sports Water Bottle", "Cricket Ball", "Volleyball", "Resistance Bands", "Gym Gloves", "Fitness Roller", "Table Tennis Set", "Cycling Helmet", "Sports Backpack", "Training Cones"});
    }

    private static void addCategory(String category, int firstId, double basePrice, String[] names) {
        for (int i = 0; i < names.length; i++) {
            PRODUCTS.add(new Product(firstId + i, names[i], basePrice + i * 100.0, category));
        }
    }

    public static List<Product> getAllProducts() {
        return Collections.unmodifiableList(PRODUCTS);
    }

    public static Product findById(int id) {
        for (Product p : PRODUCTS) if (p.getId() == id) return p;
        return null;
    }
}
