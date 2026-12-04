public class Main {
    public static void main (String[] args){
        System.out.println("===============================");
        System.out.println("     Welcome to CloudStock   ");
        System.out.println("  Cloud Inventory Management");
        System.out.println("===============================");
        System.out.println("Application Started Successfully");
        String productName = "Dell Latitude Laptop";
        String sku = "LAP-001";
        double price = 899.99;
        int quantity = 25;
        String warehouse = "New York";
        int lowStockThreshold = 5;
        double totalInventoryValue = price * quantity;
        boolean isAvailable = true;
    }
}
