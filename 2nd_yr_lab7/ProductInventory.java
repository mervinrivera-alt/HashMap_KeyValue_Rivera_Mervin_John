public class ProductInventory {
    private final java.util.HashMap<String, Integer> inventory = new java.util.HashMap<>();

    public boolean addProduct(String productCode, Integer quantity) {
        if (productCode == null
                || productCode.trim().isEmpty()
                || quantity == null
                || quantity < 0) {
            System.out.println("Invalid product data");
            return false;
        }

        if (inventory.containsKey(productCode)) {
            System.out.println("Product code already exists");
            return false;
        }

        inventory.put(productCode, quantity);
        return true;
    }

    public boolean updateStock(String productCode, Integer newQuantity) {
        if (productCode == null
                || productCode.trim().isEmpty()
                || newQuantity == null
                || newQuantity < 0) {
            System.out.println("Invalid stock data");
            return false;
        }

        if (!inventory.containsKey(productCode)) {
            System.out.println("Product code not found");
            return false;
        }

        inventory.put(productCode, newQuantity);
        return true;
    }

    public void displayProducts() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty");
            return;
        }

        for (java.util.Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.print("[ "+entry.getKey() + " -> " + entry.getValue() + " ]\n");
        }
    }

    public static void main(String[] args) {
        ProductInventory manager = new ProductInventory();

        System.out.print("Product Availablility: ");
        manager.displayProducts();

        System.out.println("\nIncoding products.....\n");
        manager.addProduct("P100", 25);
        manager.addProduct("P200", 10);

        System.out.println("Product Availablility: ");
        manager.displayProducts();

        System.out.println("\nAtempting to add existing ID....");
        manager.addProduct("P100", 50);

        System.out.println("\nAtempting to update existing ID....");
        manager.updateStock("P200", 30);
        System.out.println("Product Availablility: ");
        manager.displayProducts();

        System.out.println("\nAtempting to update non-existing ID....");
        manager.updateStock("P999", 5);
    }
}
