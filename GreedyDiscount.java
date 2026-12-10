public class GreedyDiscount {
    public double calculateDiscount(double subtotal) {
        if (subtotal >= 10000) return subtotal * 0.15;
        if (subtotal >= 5000) return subtotal * 0.10;
        if (subtotal >= 2000) return subtotal * 0.05;
        return 0;
    }
    public void showDiscount(double subtotal) {
        double discount = calculateDiscount(subtotal);
        System.out.printf("Subtotal: Rs.%.2f%nDiscount: Rs.%.2f%nFinal amount: Rs.%.2f%n", subtotal, discount, subtotal - discount);
    }
}