public class Product {
    String productName;
    String sku;
    double price;
    int quantity;
    String warehouse;
    int lowStockThreshold;

    public void displayProductInfo(){
        System.out.println("Product: " + productName);
        System.out.println("SKU: " + sku);
        System.out.println("Price: $" + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Warehouse: " + warehouse);
        System.out.println("Low Stock Threshold: " + lowStockThreshold);
        System.out.println("Total Inventory Value: $" + calculateInventoryValue());
        System.out.println("Available: " + isAvailable());
        System.out.println("Stock Status: " + getStockStatus());
    }

    public double calculateInventoryValue(){
        return price * quantity;
    }

    public boolean isAvailable(){
        return quantity > 0;
    }
    public String getStockStatus(){
        if (quantity == 0){
            return "Out of Stock";
        }
        else if(quantity <= lowStockThreshold){
            return "Low Stock";
        }
        else {
            return "Sufficient Stock";
        }
    }
}
