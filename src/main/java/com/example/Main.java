public class Main {
    public static void main(String[] args) {
        // Create a customer
        Customer customer = new Customer(1, "Anna", "anna@example.com");

        // Create products
        Product notebook = new Product(1, "Notebook", 10.99);
        Product pen = new Product(2, "Pen", 0.99);
        Product backpack = new Product(3, "Backpack", 49.99);
        Product waterBottle = new Product(4, "Water Bottle", 9.99);
        Product calculator = new Product(5, "Calculator", 19.99);
        Product headphones = new Product(6, "Headphones", 99.99);
        Product charger = new Product(7, "Charger", 5.99);
        Product mouse = new Product(8, "Mouse", 19.99);
        Product usbCable = new Product(9, "USB Cable", 4.99);
        Product planner = new Product(10, "Planner", 14.99);

        // Create an order
        Order order = new Order(1, customer);
        order.addProduct(notebook);
        order.addProduct(pen);
        order.addProduct(backpack);
        order.addProduct(waterBottle);
        order.addProduct(calculator);
        order.addProduct(headphones);
        order.addProduct(charger);
        order.addProduct(mouse);
        order.addProduct(usbCable);
        order.addProduct(planner);

        // Print order summary
        order.printOrderSummary();
    }
}
