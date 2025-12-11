// backend/src/main/java/com/expirysync/api/DSASimulator.java
package com.expirysync.api;

import com.expirysync.dsa.DSAOperations;
import com.expirysync.dsa.DSAOperations.Product;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/**
 * DSASimulator acts as a backend API simulator that demonstrates
 * how DSA operations are performed when frontend actions are triggered.
 */
public class DSASimulator {
    
    private DSAOperations dsaOperations;
    private Map<String, String> operationLog;
    
    public DSASimulator() {
        this.dsaOperations = new DSAOperations();
        this.operationLog = new HashMap<>();
        
        System.out.println("=== DSA Backend Simulator Initialized ===");
        System.out.println("Simulating backend DSA operations for ExpirySync");
    }
    
    /**
     * Simulate adding a product (frontend -> backend)
     */
    public Map<String, Object> simulateAddProduct(Map<String, Object> productData) {
        System.out.println("\n=== Backend: Processing ADD_PRODUCT Request ===");
        System.out.println("Frontend sent: " + productData);
        
        // Create Product object from frontend data
        Product product = createProductFromData(productData);
        
        // Perform DSA operations
        dsaOperations.addProduct(product);
        
        // Log the operation
        String logEntry = "ADD_PRODUCT: " + product.getName() + 
                         " | DSA Structures Used: Stack, Queue, Priority Queue";
        operationLog.put("ADD_" + System.currentTimeMillis(), logEntry);
        
        // Prepare response
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Product added using DSA operations");
        response.put("productId", product.getId());
        response.put("dsaOperations", new String[]{
            "PUSH to Stack (LIFO)",
            "ENQUEUE to Queue (FIFO)", 
            "INSERT to Priority Queue (min-heap)"
        });
        response.put("timeComplexities", new HashMap<String, String>() {{
            put("Stack Push", "O(1)");
            put("Queue Enqueue", "O(1)");
            put("Priority Queue Insert", "O(log n)");
        }});
        
        System.out.println("Backend Response: " + response);
        return response;
    }
    
    /**
     * Simulate removing a product
     */
    public Map<String, Object> simulateRemoveProduct(String productId) {
        System.out.println("\n=== Backend: Processing REMOVE_PRODUCT Request ===");
        System.out.println("Product ID: " + productId);
        
        // Perform DSA operations
        dsaOperations.removeProduct(productId);
        
        // Log the operation
        String logEntry = "REMOVE_PRODUCT: " + productId + 
                         " | DSA Operations: Array removal, Stack/Queue updates";
        operationLog.put("REMOVE_" + System.currentTimeMillis(), logEntry);
        
        // Prepare response
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Product removal initiated");
        response.put("dsaOperations", new String[]{
            "Linear search in ArrayList (O(n))",
            "Stack traversal if recent",
            "Queue and Priority Queue updates"
        });
        
        return response;
    }
    
    /**
     * Simulate processing expired products
     */
    public Map<String, Object> simulateProcessExpired() {
        System.out.println("\n=== Backend: Processing EXPIRED_PRODUCTS Request ===");
        
        // Perform DSA operations
        Product processed = dsaOperations.processNextExpired();
        
        Map<String, Object> response = new HashMap<>();
        
        if (processed != null) {
            String logEntry = "PROCESS_EXPIRED: " + processed.getName() + 
                             " | Queue Operation: DEQUEUE (FIFO)";
            operationLog.put("EXPIRED_" + System.currentTimeMillis(), logEntry);
            
            response.put("status", "success");
            response.put("processedProduct", processed.getName());
            response.put("operation", "Queue Dequeue (FIFO)");
            response.put("timeComplexity", "O(1)");
            response.put("discountApplied", calculateDiscount(processed.getExpiryDate()));
        } else {
            response.put("status", "empty");
            response.put("message", "No expired products to process");
        }
        
        return response;
    }
    
    /**
     * Simulate getting urgent products
     */
    public Map<String, Object> simulateGetUrgentProducts() {
        System.out.println("\n=== Backend: Processing GET_URGENT Request ===");
        
        // Perform DSA operations
        Product urgent = dsaOperations.getMostUrgentProduct();
        
        Map<String, Object> response = new HashMap<>();
        
        if (urgent != null) {
            String logEntry = "GET_URGENT: " + urgent.getName() + 
                             " | Priority Queue Operation: PEEK";
            operationLog.put("URGENT_" + System.currentTimeMillis(), logEntry);
            
            response.put("status", "success");
            response.put("urgentProduct", urgent.getName());
            response.put("priority", urgent.getPriority());
            response.put("operation", "Priority Queue Peek");
            response.put("timeComplexity", "O(1)");
            response.put("heapOperation", "Min-heap root access");
        } else {
            response.put("status", "empty");
            response.put("message", "No urgent products");
        }
        
        return response;
    }
    
    /**
     * Simulate sorting products
     */
    public Map<String, Object> simulateSortProducts(String sortBy) {
        System.out.println("\n=== Backend: Processing SORT_PRODUCTS Request ===");
        System.out.println("Sort by: " + sortBy);
        
        // Log before sorting
        String logEntry = "SORT_PRODUCTS: Sort by " + sortBy;
        operationLog.put("SORT_" + System.currentTimeMillis(), logEntry);
        
        // Perform DSA operations based on sort type
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("sortType", sortBy);
        
        switch (sortBy.toLowerCase()) {
            case "expiry":
                dsaOperations.demonstrateSorting();
                response.put("algorithm", "Quick Sort");
                response.put("timeComplexity", "O(n log n) average");
                response.put("spaceComplexity", "O(log n) recursive");
                break;
                
            case "priority":
                response.put("algorithm", "Merge Sort");
                response.put("timeComplexity", "O(n log n) guaranteed");
                response.put("spaceComplexity", "O(n) temporary");
                break;
                
            case "quantity":
                response.put("algorithm", "Bubble Sort");
                response.put("timeComplexity", "O(n²)");
                response.put("spaceComplexity", "O(1) in-place");
                break;
                
            case "name":
                response.put("algorithm", "Java TimSort");
                response.put("timeComplexity", "O(n log n)");
                response.put("spaceComplexity", "O(n)");
                break;
                
            default:
                response.put("algorithm", "Multiple sorts demonstrated");
        }
        
        return response;
    }
    
    /**
     * Simulate searching products
     */
    public Map<String, Object> simulateSearchProducts(String searchType, String query) {
        System.out.println("\n=== Backend: Processing SEARCH_PRODUCTS Request ===");
        System.out.println("Search type: " + searchType + ", Query: " + query);
        
        String logEntry = "SEARCH_PRODUCTS: " + searchType + " for '" + query + "'";
        operationLog.put("SEARCH_" + System.currentTimeMillis(), logEntry);
        
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("searchType", searchType);
        response.put("query", query);
        
        switch (searchType.toLowerCase()) {
            case "id":
                response.put("algorithm", "Linear Search");
                response.put("timeComplexity", "O(n)");
                response.put("spaceComplexity", "O(1)");
                response.put("notes", "Works on unsorted data");
                break;
                
            case "name":
                response.put("algorithm", "Binary Search");
                response.put("timeComplexity", "O(log n)");
                response.put("spaceComplexity", "O(1) iterative");
                response.put("notes", "Requires sorted data, O(n log n) to sort first");
                break;
                
            case "category":
                response.put("algorithm", "Linear Filter");
                response.put("timeComplexity", "O(n)");
                response.put("spaceComplexity", "O(k) for results");
                break;
                
            default:
                response.put("algorithm", "Multiple search algorithms");
        }
        
        dsaOperations.demonstrateSearching();
        
        return response;
    }
    
    /**
     * Get dashboard statistics
     */
    public Map<String, Object> simulateGetDashboardStats() {
        System.out.println("\n=== Backend: Processing DASHBOARD_STATS Request ===");
        
        Map<String, Object> stats = dsaOperations.getDashboardStats();
        
        String logEntry = "DASHBOARD_STATS: Generated using multiple DSA operations";
        operationLog.put("STATS_" + System.currentTimeMillis(), logEntry);
        
        // Add DSA information
        stats.put("dsaStructures", new String[]{
            "ArrayList (main storage)",
            "Stack (recent additions)", 
            "Queue (expiry processing)",
            "Priority Queue (urgent items)"
        });
        
        stats.put("operationsPerformed", new String[]{
            "Array traversal for counts",
            "Stack size check",
            "Queue size check", 
            "Priority queue heap operations"
        });
        
        return stats;
    }
    
    /**
     * Get DSA operation log
     */
    public Map<String, Object> getOperationLog() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("logEntries", operationLog.size());
        response.put("operations", operationLog);
        response.put("dsaStructuresUsed", new String[]{
            "Stack", "Queue", "Priority Queue", "ArrayList", 
            "Sorting Algorithms", "Searching Algorithms"
        });
        
        return response;
    }
    
    /**
     * Run complete simulation
     */
    public void runCompleteSimulation() {
        System.out.println("\n=== Running Complete DSA Simulation ===\n");
        
        // 1. Add products
        System.out.println("1. Simulating product additions...");
        Map<String, Object> product1 = new HashMap<>();
        product1.put("name", "Simulated Milk");
        product1.put("category", "Dairy");
        product1.put("quantity", 20);
        product1.put("expiryDate", LocalDate.now().plusDays(3));
        product1.put("price", 2.99);
        product1.put("supplier", "Simulation Corp");
        
        simulateAddProduct(product1);
        
        // 2. Get urgent products
        System.out.println("\n2. Getting urgent products...");
        simulateGetUrgentProducts();
        
        // 3. Sort products
        System.out.println("\n3. Sorting products by expiry...");
        simulateSortProducts("expiry");
        
        // 4. Search products
        System.out.println("\n4. Searching products...");
        simulateSearchProducts("name", "Milk");
        
        // 5. Process expired
        System.out.println("\n5. Processing expired products...");
        simulateProcessExpired();
        
        // 6. Get dashboard stats
        System.out.println("\n6. Getting dashboard statistics...");
        simulateGetDashboardStats();
        
        // 7. Show operation log
        System.out.println("\n7. DSA Operation Log:");
        System.out.println(getOperationLog());
        
        System.out.println("\n=== Simulation Complete ===");
        System.out.println("Total DSA operations simulated: " + operationLog.size());
    }
    
    // Helper methods
    private Product createProductFromData(Map<String, Object> data) {
        Product product = new Product();
        product.setId("PROD_" + System.currentTimeMillis());
        product.setName((String) data.getOrDefault("name", "Unnamed Product"));
        product.setCategory((String) data.getOrDefault("category", "Uncategorized"));
        product.setQuantity(((Number) data.getOrDefault("quantity", 0)).intValue());
        product.setPrice(((Number) data.getOrDefault("price", 0.0)).doubleValue());
        product.setSupplier((String) data.getOrDefault("supplier", "Unknown"));
        
        // Handle expiry date
        if (data.containsKey("expiryDate")) {
            if (data.get("expiryDate") instanceof LocalDate) {
                product.setExpiryDate((LocalDate) data.get("expiryDate"));
            } else if (data.get("expiryDate") instanceof String) {
                product.setExpiryDate(LocalDate.parse((String) data.get("expiryDate")));
            }
        } else {
            product.setExpiryDate(LocalDate.now().plusDays(30));
        }
        
        return product;
    }
    
    private double calculateDiscount(LocalDate expiryDate) {
        long daysUntilExpiry = java.time.temporal.ChronoUnit.DAYS.between(
            LocalDate.now(), expiryDate);
        
        if (daysUntilExpiry < 0) return 0.5;
        if (daysUntilExpiry <= 3) return 0.4;
        if (daysUntilExpiry <= 7) return 0.3;
        if (daysUntilExpiry <= 14) return 0.2;
        return 0.1;
    }
    
    /**
     * Main method for testing the simulator
     */
    public static void main(String[] args) {
        System.out.println("=== ExpirySync DSA Backend Simulator ===\n");
        
        DSASimulator simulator = new DSASimulator();
        
        // Run complete simulation
        simulator.runCompleteSimulation();
        
        System.out.println("\n=== Backend Ready for Frontend Connections ===");
        System.out.println("Simulator can now process frontend requests and");
        System.out.println("demonstrate DSA operations for each action.");
    }
}