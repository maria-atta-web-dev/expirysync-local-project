// backend/src/main/java/com/expirysync/dsa/DSAOperations.java
package com.expirysync.dsa;

import java.time.LocalDate;
import java.util.*;

/**
 * DSAOperations integrates all DSA structures and demonstrates their usage
 * in the ExpirySync inventory management system.
 */
public class DSAOperations {
    
    // DSA Structure instances
    private InventoryStack recentProductsStack;
    private ExpiryQueue expiryProcessingQueue;
    private PriorityExpiryQueue urgentProductsQueue;
    private ProductSorter productSorter;
    private ProductSearch productSearch;
    
    // Main product storage
    private List<Product> allProducts;
    
    public DSAOperations() {
        // Initialize all DSA structures
        this.recentProductsStack = new InventoryStack(50);
        this.expiryProcessingQueue = new ExpiryQueue(100);
        this.urgentProductsQueue = new PriorityExpiryQueue(100);
        this.productSorter = new ProductSorter();
        this.productSearch = new ProductSearch();
        
        this.allProducts = new ArrayList<>();
        
        System.out.println("\n=== DSA Operations Initialized ===");
        System.out.println("Inventory Stack: For recent product additions (LIFO)");
        System.out.println("Expiry Queue: For expiry date processing (FIFO)");
        System.out.println("Priority Queue: For urgent products (min-heap)");
        System.out.println("Product Sorter: Various sorting algorithms");
        System.out.println("Product Search: Various searching algorithms");
    }
    
    /**
     * Add a new product using all DSA structures
     */
    public void addProduct(Product product) {
        System.out.println("\n=== Adding New Product: " + product.getName() + " ===");
        
        // 1. Add to main storage
        allProducts.add(product);
        System.out.println("1. Added to main storage (ArrayList)");
        
        // 2. Push to stack (recent products)
        recentProductsStack.push(convertToStackProduct(product));
        System.out.println("2. Pushed to Inventory Stack (LIFO)");
        
        // 3. Enqueue to expiry queue
        expiryProcessingQueue.enqueue(convertToQueueProduct(product));
        System.out.println("3. Enqueued to Expiry Queue (FIFO)");
        
        // 4. Insert to priority queue
        urgentProductsQueue.insert(convertToPriorityProduct(product));
        System.out.println("4. Inserted to Priority Queue (min-heap)");
        
        System.out.println("Product added successfully using all DSA structures!");
        printDSAStatus();
    }
    
    /**
     * Remove a product using DSA operations
     */
    public void removeProduct(String productId) {
        System.out.println("\n=== Removing Product ID: " + productId + " ===");
        
        // 1. Find product in main storage
        Product productToRemove = null;
        for (Product product : allProducts) {
            if (product.getId().equals(productId)) {
                productToRemove = product;
                break;
            }
        }
        
        if (productToRemove == null) {
            System.out.println("Product not found!");
            return;
        }
        
        // 2. Remove from main storage
        allProducts.remove(productToRemove);
        System.out.println("1. Removed from main storage");
        
        // 3. Try to remove from stack (if it's recent)
        System.out.println("2. Attempting to remove from stack...");
        InventoryStack.Product stackProduct = recentProductsStack.search(productId);
        if (stackProduct != null) {
            // Stack doesn't support direct removal by ID, so we'll simulate
            System.out.println("   Found in stack, would require stack traversal");
        }
        
        // 4. Remove from queue
        System.out.println("3. Removing from expiry queue...");
        // Queue would need to be processed to find the product
        
        // 5. Remove from priority queue
        System.out.println("4. Updating priority queue...");
        // Priority queue would need recalculation
        
        System.out.println("Product removal operations initiated!");
        printDSAStatus();
    }
    
    /**
     * Process next expired product using queue operations
     */
    public Product processNextExpired() {
        System.out.println("\n=== Processing Next Expired Product ===");
        
        // 1. Get next from expiry queue
        ExpiryQueue.Product expiredProduct = expiryProcessingQueue.dequeue();
        
        if (expiredProduct == null) {
            System.out.println("No expired products in queue");
            return null;
        }
        
        System.out.println("Processing: " + expiredProduct.getName());
        System.out.println("Days expired: " + 
            expiredProduct.getDaysUntilExpiry(LocalDate.now()));
        
        // 2. Apply discount based on expiry
        double discount = calculateDiscount(expiredProduct.getExpiryDate());
        expiredProduct.setDiscount(discount);
        System.out.println("Applied discount: " + (discount * 100) + "%");
        
        // 3. Update priority queue
        System.out.println("Updating priority queue...");
        // Priority queue would remove this item
        
        return convertToProduct(expiredProduct);
    }
    
    /**
     * Get most urgent product using priority queue
     */
    public Product getMostUrgentProduct() {
        System.out.println("\n=== Getting Most Urgent Product ===");
        
        // 1. Peek at priority queue
        PriorityExpiryQueue.Product urgentProduct = urgentProductsQueue.peekMostUrgent();
        
        if (urgentProduct == null) {
            System.out.println("No urgent products");
            return null;
        }
        
        System.out.println("Most urgent: " + urgentProduct.getName());
        System.out.println("Priority: " + urgentProduct.getPriority());
        System.out.println("Status: " + urgentProduct.getStatus());
        
        // 2. Show heap structure
        urgentProductsQueue.printHeapStructure();
        
        return convertToProduct(urgentProduct);
    }
    
    /**
     * Sort products using different algorithms
     */
    public void demonstrateSorting() {
        System.out.println("\n=== Demonstrating Sorting Algorithms ===");
        
        if (allProducts.isEmpty()) {
            System.out.println("No products to sort");
            return;
        }
        
        // Convert to sortable products
        List<ProductSorter.Product> sortableProducts = convertToSortableProducts();
        
        // 1. Quick Sort by expiry
        System.out.println("\n1. Quick Sort by Expiry Date:");
        List<ProductSorter.Product> quickSorted = productSorter.quickSortByExpiry(sortableProducts);
        printSortedProducts(quickSorted, "Expiry Date");
        
        // 2. Merge Sort by priority
        System.out.println("\n2. Merge Sort by Priority:");
        List<ProductSorter.Product> mergeSorted = productSorter.mergeSortByPriority(sortableProducts);
        printSortedProducts(mergeSorted, "Priority");
        
        // 3. Bubble Sort by quantity
        System.out.println("\n3. Bubble Sort by Quantity:");
        List<ProductSorter.Product> bubbleSorted = productSorter.bubbleSortByQuantity(sortableProducts);
        printSortedProducts(bubbleSorted, "Quantity");
        
        // 4. Compare all algorithms
        System.out.println("\n4. Comparing Sorting Algorithms:");
        productSorter.compareSortingAlgorithms(sortableProducts);
    }
    
    /**
     * Search products using different algorithms
     */
    public void demonstrateSearching() {
        System.out.println("\n=== Demonstrating Searching Algorithms ===");
        
        if (allProducts.isEmpty()) {
            System.out.println("No products to search");
            return;
        }
        
        // Convert to searchable products
        List<ProductSearch.Product> searchableProducts = convertToSearchableProducts();
        
        // Get a sample product for searching
        if (!searchableProducts.isEmpty()) {
            ProductSearch.Product sampleProduct = searchableProducts.get(0);
            
            // 1. Linear Search
            System.out.println("\n1. Linear Search by ID:");
            ProductSearch.Product linearResult = productSearch.linearSearchById(
                searchableProducts, sampleProduct.getId());
            
            // 2. Binary Search
            System.out.println("\n2. Binary Search by Name:");
            ProductSearch.Product binaryResult = productSearch.binarySearchByName(
                searchableProducts, sampleProduct.getName());
            
            // 3. Advanced Search
            System.out.println("\n3. Advanced Search by Category:");
            List<ProductSearch.Product> categoryResults = productSearch.searchByCategory(
                searchableProducts, sampleProduct.getCategory());
            
            // 4. Compare search algorithms
            System.out.println("\n4. Comparing Search Algorithms:");
            productSearch.compareSearchAlgorithms(
                searchableProducts, 
                sampleProduct.getId(), 
                sampleProduct.getName()
            );
        }
    }
    
    /**
     * Get dashboard statistics using DSA operations
     */
    public Map<String, Object> getDashboardStats() {
        System.out.println("\n=== Generating Dashboard Statistics ===");
        
        Map<String, Object> stats = new HashMap<>();
        
        // 1. Total products
        stats.put("totalProducts", allProducts.size());
        System.out.println("1. Total Products: " + allProducts.size());
        
        // 2. Recent additions (from stack)
        stats.put("recentAdditions", recentProductsStack.size());
        System.out.println("2. Recent Additions: " + recentProductsStack.size());
        
        // 3. Products in queue
        stats.put("inQueue", expiryProcessingQueue.size());
        System.out.println("3. In Expiry Queue: " + expiryProcessingQueue.size());
        
        // 4. Urgent products (priority <= 2)
        stats.put("urgentProducts", getUrgentProductsCount());
        System.out.println("4. Urgent Products: " + getUrgentProductsCount());
        
        // 5. Expiring soon (next 7 days)
        stats.put("expiringSoon", getExpiringSoonCount(7));
        System.out.println("5. Expiring in 7 days: " + getExpiringSoonCount(7));
        
        // 6. Low stock (quantity < 10)
        stats.put("lowStock", getLowStockCount());
        System.out.println("6. Low Stock (<10): " + getLowStockCount());
        
        return stats;
    }
    
    /**
     * Print current status of all DSA structures
     */
    public void printDSAStatus() {
        System.out.println("\n=== DSA Structures Status ===");
        System.out.println("1. Inventory Stack:");
        System.out.println("   Size: " + recentProductsStack.size());
        System.out.println("   Top: " + 
            (recentProductsStack.isEmpty() ? "Empty" : 
             recentProductsStack.peek().getName()));
        System.out.println("   Operation: LIFO (Last In First Out)");
        
        System.out.println("\n2. Expiry Queue:");
        System.out.println("   Size: " + expiryProcessingQueue.size());
        System.out.println("   Next: " + 
            (expiryProcessingQueue.isEmpty() ? "Empty" : 
             expiryProcessingQueue.peekNext().getName()));
        System.out.println("   Operation: FIFO (First In First Out)");
        
        System.out.println("\n3. Priority Queue:");
        System.out.println("   Size: " + urgentProductsQueue.size());
        System.out.println("   Most Urgent: " + 
            (urgentProductsQueue.isEmpty() ? "Empty" : 
             urgentProductsQueue.peekMostUrgent().getName()));
        System.out.println("   Operation: Min-Heap (Priority based)");
        
        System.out.println("\n4. Main Storage (ArrayList):");
        System.out.println("   Size: " + allProducts.size());
        System.out.println("   Operation: Random access, O(1) get/set");
        
        System.out.println("\n=== Time Complexity Summary ===");
        System.out.println("Stack Operations: O(1) push/pop/peek");
        System.out.println("Queue Operations: O(1) enqueue/dequeue/peek");
        System.out.println("Priority Queue: O(log n) insert/remove, O(1) peek");
        System.out.println("Array List: O(1) get/set, O(n) insert/remove");
        System.out.println("Sorting: O(n log n) for efficient sorts");
        System.out.println("Searching: O(n) linear, O(log n) binary");
    }
    
    /**
     * Demonstrate a complete workflow
     */
    public void demonstrateCompleteWorkflow() {
        System.out.println("\n=== Complete DSA Workflow Demonstration ===");
        
        // 1. Add sample products
        System.out.println("\n1. Adding Sample Products:");
        addSampleProducts();
        
        // 2. Show DSA status
        printDSAStatus();
        
        // 3. Demonstrate sorting
        demonstrateSorting();
        
        // 4. Demonstrate searching
        demonstrateSearching();
        
        // 5. Process expired products
        System.out.println("\n5. Processing Expired Products:");
        processNextExpired();
        
        // 6. Get urgent products
        System.out.println("\n6. Getting Urgent Products:");
        getMostUrgentProduct();
        
        // 7. Get dashboard stats
        System.out.println("\n7. Dashboard Statistics:");
        getDashboardStats();
        
        System.out.println("\n=== Workflow Complete ===");
    }
    
    // Helper methods
    private void addSampleProducts() {
        // Add 5 sample products
        LocalDate today = LocalDate.now();
        
        Product[] sampleProducts = {
            new Product("1", "Milk", "Dairy", 25, today.plusDays(2), 2.99, "Dairy Corp"),
            new Product("2", "Eggs", "Dairy", 12, today.plusDays(30), 4.50, "Farm Fresh"),
            new Product("3", "Bread", "Bakery", 8, today.minusDays(1), 3.25, "Bakery Inc"),
            new Product("4", "Yogurt", "Dairy", 15, today.plusDays(5), 1.99, "Yogurt Co"),
            new Product("5", "Juice", "Beverages", 20, today.plusDays(45), 3.75, "Juice Factory")
        };
        
        for (Product product : sampleProducts) {
            addProduct(product);
        }
    }
    
    private int getUrgentProductsCount() {
        int count = 0;
        for (Product product : allProducts) {
            if (product.getPriority() <= 2) {
                count++;
            }
        }
        return count;
    }
    
    private int getExpiringSoonCount(int days) {
        LocalDate targetDate = LocalDate.now().plusDays(days);
        int count = 0;
        
        for (Product product : allProducts) {
            if (product.getExpiryDate().isBefore(targetDate) && 
                product.getExpiryDate().isAfter(LocalDate.now())) {
                count++;
            }
        }
        return count;
    }
    
    private int getLowStockCount() {
        int count = 0;
        for (Product product : allProducts) {
            if (product.getQuantity() < 10) {
                count++;
            }
        }
        return count;
    }
    
    private double calculateDiscount(LocalDate expiryDate) {
        long daysUntilExpiry = java.time.temporal.ChronoUnit.DAYS.between(
            LocalDate.now(), expiryDate);
        
        if (daysUntilExpiry < 0) return 0.5; // Expired
        if (daysUntilExpiry <= 3) return 0.4; // 1-3 days
        if (daysUntilExpiry <= 7) return 0.3; // 4-7 days
        if (daysUntilExpiry <= 14) return 0.2; // 8-14 days
        return 0.1; // 15+ days
    }
    
    // Conversion methods between different Product types
    private InventoryStack.Product convertToStackProduct(Product product) {
        InventoryStack.Product stackProduct = new InventoryStack.Product();
        stackProduct.setId(product.getId());
        stackProduct.setName(product.getName());
        stackProduct.setCategory(product.getCategory());
        stackProduct.setQuantity(product.getQuantity());
        stackProduct.setExpiryDate(product.getExpiryDate());
        stackProduct.setPrice(product.getPrice());
        stackProduct.setSupplier(product.getSupplier());
        return stackProduct;
    }
    
    private ExpiryQueue.Product convertToQueueProduct(Product product) {
        ExpiryQueue.Product queueProduct = new ExpiryQueue.Product();
        queueProduct.setId(product.getId());
        queueProduct.setName(product.getName());
        queueProduct.setCategory(product.getCategory());
        queueProduct.setQuantity(product.getQuantity());
        queueProduct.setExpiryDate(product.getExpiryDate());
        queueProduct.setPrice(product.getPrice());
        queueProduct.setSupplier(product.getSupplier());
        return queueProduct;
    }
    
    private PriorityExpiryQueue.Product convertToPriorityProduct(Product product) {
        PriorityExpiryQueue.Product priorityProduct = new PriorityExpiryQueue.Product();
        priorityProduct.setId(product.getId());
        priorityProduct.setName(product.getName());
        priorityProduct.setCategory(product.getCategory());
        priorityProduct.setQuantity(product.getQuantity());
        priorityProduct.setExpiryDate(product.getExpiryDate());
        priorityProduct.setPrice(product.getPrice());
        priorityProduct.setSupplier(product.getSupplier());
        return priorityProduct;
    }
    
    private Product convertToProduct(ExpiryQueue.Product queueProduct) {
        Product product = new Product();
        product.setId(queueProduct.getId());
        product.setName(queueProduct.getName());
        product.setCategory(queueProduct.getCategory());
        product.setQuantity(queueProduct.getQuantity());
        product.setExpiryDate(queueProduct.getExpiryDate());
        product.setPrice(queueProduct.getPrice());
        product.setSupplier(queueProduct.getSupplier());
        return product;
    }
    
    private Product convertToPriorityProduct(PriorityExpiryQueue.Product priorityProduct) {
        Product product = new Product();
        product.setId(priorityProduct.getId());
        product.setName(priorityProduct.getName());
        product.setCategory(priorityProduct.getCategory());
        product.setQuantity(priorityProduct.getQuantity());
        product.setExpiryDate(priorityProduct.getExpiryDate());
        product.setPrice(priorityProduct.getPrice());
        product.setSupplier(priorityProduct.getSupplier());
        return product;
    }
    
    private List<ProductSorter.Product> convertToSortableProducts() {
        List<ProductSorter.Product> sortableProducts = new ArrayList<>();
        for (Product product : allProducts) {
            ProductSorter.Product sortableProduct = new ProductSorter.Product();
            sortableProduct.setId(product.getId());
            sortableProduct.setName(product.getName());
            sortableProduct.setCategory(product.getCategory());
            sortableProduct.setQuantity(product.getQuantity());
            sortableProduct.setExpiryDate(product.getExpiryDate());
            sortableProduct.setPrice(product.getPrice());
            sortableProduct.setSupplier(product.getSupplier());
            
            // Calculate priority for sorting
            long daysUntilExpiry = java.time.temporal.ChronoUnit.DAYS.between(
                LocalDate.now(), product.getExpiryDate());
            if (daysUntilExpiry < 0) sortableProduct.setPriority(0);
            else if (daysUntilExpiry <= 7) sortableProduct.setPriority(1);
            else sortableProduct.setPriority(2);
            
            sortableProducts.add(sortableProduct);
        }
        return sortableProducts;
    }
    
    private List<ProductSearch.Product> convertToSearchableProducts() {
        List<ProductSearch.Product> searchableProducts = new ArrayList<>();
        for (Product product : allProducts) {
            ProductSearch.Product searchableProduct = new ProductSearch.Product();
            searchableProduct.setId(product.getId());
            searchableProduct.setName(product.getName());
            searchableProduct.setCategory(product.getCategory());
            searchableProduct.setQuantity(product.getQuantity());
            searchableProduct.setPrice(product.getPrice());
            searchableProduct.setSupplier(product.getSupplier());
            
            // Calculate status for searching
            long daysUntilExpiry = java.time.temporal.ChronoUnit.DAYS.between(
                LocalDate.now(), product.getExpiryDate());
            if (daysUntilExpiry < 0) searchableProduct.setStatus("Expired");
            else if (daysUntilExpiry <= 7) searchableProduct.setStatus("Expiring Soon");
            else searchableProduct.setStatus("Healthy");
            
            searchableProducts.add(searchableProduct);
        }
        return searchableProducts;
    }
    
    private void printSortedProducts(List<ProductSorter.Product> products, String sortBy) {
        System.out.println("Sorted by " + sortBy + ":");
        for (int i = 0; i < Math.min(5, products.size()); i++) {
            ProductSorter.Product p = products.get(i);
            System.out.println("  " + (i + 1) + ". " + p.getName() + 
                             " - " + getSortValue(p, sortBy));
        }
        if (products.size() > 5) {
            System.out.println("  ... and " + (products.size() - 5) + " more");
        }
    }
    
    private String getSortValue(ProductSorter.Product product, String sortBy) {
        switch (sortBy) {
            case "Expiry Date":
                return product.getExpiryDate().toString();
            case "Priority":
                return String.valueOf(product.getPriority());
            case "Quantity":
                return String.valueOf(product.getQuantity());
            default:
                return "";
        }
    }
    
    /**
     * Main Product class for DSAOperations
     */
    public static class Product {
        private String id;
        private String name;
        private String category;
        private int quantity;
        private LocalDate expiryDate;
        private String status;
        private int priority;
        private double price;
        private String supplier;
        
        // Constructors
        public Product() {}
        
        public Product(String id, String name, String category, int quantity, 
                      LocalDate expiryDate, double price, String supplier) {
            this.id = id;
            this.name = name;
            this.category = category;
            this.quantity = quantity;
            this.expiryDate = expiryDate;
            this.price = price;
            this.supplier = supplier;
            
            // Calculate initial status and priority
            updateStatusAndPriority();
        }
        
        // Getters and Setters
        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        
        public String getCategory() { return category; }
        public void setCategory(String category) { this.category = category; }
        
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
        
        public LocalDate getExpiryDate() { return expiryDate; }
        public void setExpiryDate(LocalDate expiryDate) { 
            this.expiryDate = expiryDate; 
            updateStatusAndPriority();
        }
        
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        
        public int getPriority() { return priority; }
        public void setPriority(int priority) { this.priority = priority; }
        
        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }
        
        public String getSupplier() { return supplier; }
        public void setSupplier(String supplier) { this.supplier = supplier; }
        
        // Helper methods
        private void updateStatusAndPriority() {
            if (expiryDate == null) return;
            
            LocalDate today = LocalDate.now();
            long daysUntilExpiry = java.time.temporal.ChronoUnit.DAYS.between(
                today, expiryDate);
            
            if (daysUntilExpiry < 0) {
                this.status = "Expired";
                this.priority = 0;
            } else if (daysUntilExpiry <= 3) {
                this.status = "Critical";
                this.priority = 1;
            } else if (daysUntilExpiry <= 7) {
                this.status = "Urgent";
                this.priority = 2;
            } else if (daysUntilExpiry <= 15) {
                this.status = "Warning";
                this.priority = 3;
            } else {
                this.status = "Healthy";
                this.priority = 4;
            }
        }
        
        public long getDaysUntilExpiry(LocalDate date) {
            return java.time.temporal.ChronoUnit.DAYS.between(date, expiryDate);
        }
        
        @Override
        public String toString() {
            return "Product{" +
                   "id='" + id + '\'' +
                   ", name='" + name + '\'' +
                   ", category='" + category + '\'' +
                   ", quantity=" + quantity +
                   ", expiryDate=" + expiryDate +
                   ", status='" + status + '\'' +
                   ", priority=" + priority +
                   ", price=" + price +
                   ", supplier='" + supplier + '\'' +
                   '}';
        }
    }
    
    /**
     * Main method for testing
     */
    public static void main(String[] args) {
        System.out.println("=== ExpirySync DSA Operations Test ===\n");
        
        DSAOperations operations = new DSAOperations();
        
        // Demonstrate complete workflow
        operations.demonstrateCompleteWorkflow();
        
        System.out.println("\n=== Test Complete ===");
    }
}