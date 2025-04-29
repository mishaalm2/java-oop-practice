public class Product {
    String name;
    double price;
    int quantity;
    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    public double calculateTotalCost() {
        return price * quantity;
    }
    public void displayDetails() {
        System.out.println("Product Name: " + name);
        System.out.println("Price per Unit: " + price);
        System.out.println("Quantity: " + quantity);
    }
}
