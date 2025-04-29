public class ProductDemo {
    public static void main(String[] args) {
        Product myProduct = new Product("MacBook", 6200.0, 3);
        myProduct.displayDetails();
        double totalCost = myProduct.calculateTotalCost();
        System.out.println("Total Cost: " + totalCost);
    }
}
