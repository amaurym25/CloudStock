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
        boolean isAvailable = quantity > 0;
        System.out.println("PRODUCT INFORMATION");
        System.out.println("Product: " + productName);
        System.out.println("SKU: "+ sku);
        System.out.println("Price: $" + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Warehouse: " + warehouse);
        System.out.println("Low Stock Threshhold: " + lowStockThreshold);
        System.out.println("Available: " + isAvailable);
        System.out.println("Total Inventory Value: $" + totalInventoryValue);
         if (quantity == 0){
            System.out.println("Stock Status: Out of Stock");
        }
         else if (quantity <= lowStockThreshold){
            System.out.println("Stock Status: Low Stock");
        }
         else{
            System.out.println("Stock Status: Sufficient Stock");
        }
    }
}
