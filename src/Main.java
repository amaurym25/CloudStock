public class Main {
    public static void main (String[] args){
        System.out.println("===============================");
        System.out.println("     Welcome to CloudStock   ");
        System.out.println("  Cloud Inventory Management");
        System.out.println("===============================");
        System.out.println("Application Started Successfully");
        Product product1 = new Product();
        product1.productName = "Samsung Monitor";
        product1.sku = "MON-001";
        product1.price = 249.99;
        product1.quantity = 10;
        product1.warehouse = "New York";
        product1.lowStockThreshold = 5;
        product1.displayProductInfo();
        Product product2 = new Product();
        product2.productName = "Logitech Keyboard";
        product2.sku = "KEY-001";
        product2.price = 49.99;
        product2.quantity = 3;
        product2.warehouse = "California";
        product2.lowStockThreshold = 5;
        product2.displayProductInfo();
        Product product3 = new Product();
        product3.productName = "Dell Latitude Laptop";
        product3.sku = "LAP-001";
        product3.price = 899.99;
        product3.quantity = 25;
        product3.warehouse = "New York";
        product3.lowStockThreshold = 5;
        product3.displayProductInfo();
    }
}
