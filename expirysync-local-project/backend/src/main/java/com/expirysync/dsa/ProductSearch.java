// backend/src/main/java/com/expirysync/dsa/ProductSearch.java
package com.expirysync.dsa;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * ProductSearch demonstrates various searching algorithms for inventory management.
 * Includes: Linear Search, Binary Search, and advanced search techniques
 */
public class ProductSearch {
    
    /**
     * Linear Search - Search for product by ID
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public Product linearSearchById(List<Product> products, String targetId) {
        System.out.println("\n=== Linear Search Algorithm ===");
        System.out.println("Searching for product ID: " + targetId);
        System.out.println("Dataset size: " + products.size());
        
        int comparisons = 0;
        
        for (int i = 0; i < products.size(); i++) {
            comparisons++;
            Product product = products.get(i);
            
            if (product.getId().equals(targetId)) {
                System.out.println("Product found at index: " + i);
                System.out.println("Total comparisons: " + comparisons);
                System.out.println("Time Complexity: O(n)");
                System.out.println("Space Complexity: O(1)");
                return product;
            }
            
            if (i % 100 == 0 && i > 0) {
                System.out.println("Checked " + i + " products...");
            }
        }
        
        System.out.println("Product not found!");
        System.out.println("Total comparisons: " + comparisons);
        return null;
    }
    
    /**
     * Binary Search - Search for product by name (requires sorted array)
     * Time Complexity: O(log n)
     * Space Complexity: O(1) for iterative, O(log n) for recursive
     */
    public Product binarySearchByName(List<Product> products, String targetName) {
        System.out.println("\n=== Binary Search Algorithm ===");
        System.out.println("Searching for product: " + targetName);
        System.out.println("Dataset size: " + products.size());
        
        // First, sort the products by name
        System.out.println("Sorting products by name for binary search...");
        List<Product> sortedProducts = new ArrayList<>(products);
        Collections.sort(sortedProducts, Comparator.comparing(Product::getName));
        
        System.out.println("Starting binary search...");
        
        int left = 0;
        int right = sortedProducts.size() - 1;
        int comparisons = 0;
        
        while (left <= right) {
            comparisons++;
            int mid = left + (right - left) / 2;
            Product midProduct = sortedProducts.get(mid);
            
            System.out.println("Comparison " + comparisons + 
                             ": Checking index " + mid + 
                             " - " + midProduct.getName());
            
            int comparisonResult = midProduct.getName().compareToIgnoreCase(targetName);
            
            if (comparisonResult == 0) {
                // Found the product
                System.out.println("Product found at index: " + mid);
                System.out.println("Total comparisons: " + comparisons);
                System.out.println("Time Complexity: O(log n)");
                System.out.println("Space Complexity: O(1) iterative");
                return midProduct;
            } else if (comparisonResult < 0) {
                // Search in right half
                left = mid + 1;
                System.out.println("Moving to right half: [" + left + "..." + right + "]");
            } else {
                // Search in left half
                right = mid - 1;
                System.out.println("Moving to left half: [" + left + "..." + right + "]");
            }
        }
        
        System.out.println("Product not found!");
        System.out.println("Total comparisons: " + comparisons);
        return null;
    }
    
    /**
     * Recursive Binary Search implementation
     */
    public Product recursiveBinarySearch(List<Product> sortedProducts, String targetName, 
                                        int left, int right, int depth) {
        if (left > right) {
            return null;
        }
        
        int mid = left + (right - left) / 2;
        Product midProduct = sortedProducts.get(mid);
        
        System.out.println("Depth " + depth + 
                         ": Checking index " + mid + 
                         " - " + midProduct.getName());
        
        int comparisonResult = midProduct.getName().compareToIgnoreCase(targetName);
        
        if (comparisonResult == 0) {
            return midProduct;
        } else if (comparisonResult < 0) {
            return recursiveBinarySearch(sortedProducts, targetName, 
                                        mid + 1, right, depth + 1);
        } else {
            return recursiveBinarySearch(sortedProducts, targetName, 
                                        left, mid - 1, depth + 1);
        }
    }
    
    /**
     * Search by category using linear search
     */
    public List<Product> searchByCategory(List<Product> products, String category) {
        System.out.println("\n=== Search by Category ===");
        System.out.println("Searching for category: " + category);
        
        List<Product> results = new ArrayList<>();
        int comparisons = 0;
        
        for (Product product : products) {
            comparisons++;
            if (product.getCategory().equalsIgnoreCase(category)) {
                results.add(product);
            }
        }
        
        System.out.println("Found " + results.size() + " products in category: " + category);
        System.out.println("Total comparisons: " + comparisons);
        System.out.println("Time Complexity: O(n)");
        
        return results;
    }
    
    /**
     * Search by expiry status with early termination
     */
    public List<Product> searchByStatus(List<Product> products, String status, int limit) {
        System.out.println("\n=== Search by Status with Limit ===");
        System.out.println("Searching for status: " + status + " (limit: " + limit + ")");
        
        List<Product> results = new ArrayList<>();
        int comparisons = 0;
        
        for (Product product : products) {
            comparisons++;
            if (product.getStatus().equals(status)) {
                results.add(product);
                
                if (results.size() >= limit) {
                    System.out.println("Limit reached, early termination");
                    break;
                }
            }
        }
        
        System.out.println("Found " + results.size() + " products with status: " + status);
        System.out.println("Total comparisons: " + comparisons);
        
        return results;
    }
    
    /**
     * Search by quantity range (min to max)
     */
    public List<Product> searchByQuantityRange(List<Product> products, 
                                              int minQuantity, int maxQuantity) {
        System.out.println("\n=== Search by Quantity Range ===");
        System.out.println("Searching for quantity: " + minQuantity + " to " + maxQuantity);
        
        List<Product> results = new ArrayList<>();
        int comparisons = 0;
        
        for (Product product : products) {
            comparisons++;
            if (product.getQuantity() >= minQuantity && 
                product.getQuantity() <= maxQuantity) {
                results.add(product);
            }
        }
        
        System.out.println("Found " + results.size() + 
                         " products in quantity range");
        System.out.println("Total comparisons: " + comparisons);
        
        return results;
    }
    
    /**
     * Advanced search with multiple criteria
     */
    public List<Product> advancedSearch(List<Product> products,
                                       String nameContains,
                                       String category,
                                       String status,
                                       Integer minQuantity,
                                       Integer maxQuantity) {
        System.out.println("\n=== Advanced Search ===");
        System.out.println("Criteria:");
        if (nameContains != null) System.out.println("  Name contains: " + nameContains);
        if (category != null) System.out.println("  Category: " + category);
        if (status != null) System.out.println("  Status: " + status);
        if (minQuantity != null) System.out.println("  Min Quantity: " + minQuantity);
        if (maxQuantity != null) System.out.println("  Max Quantity: " + maxQuantity);
        
        List<Product> results = new ArrayList<>();
        int comparisons = 0;
        
        for (Product product : products) {
            comparisons++;
            boolean matches = true;
            
            // Check each criterion
            if (nameContains != null && !product.getName().toLowerCase()
                    .contains(nameContains.toLowerCase())) {
                matches = false;
            }
            
            if (matches && category != null && !product.getCategory()
                    .equalsIgnoreCase(category)) {
                matches = false;
            }
            
            if (matches && status != null && !product.getStatus()
                    .equals(status)) {
                matches = false;
            }
            
            if (matches && minQuantity != null && 
                product.getQuantity() < minQuantity) {
                matches = false;
            }
            
            if (matches && maxQuantity != null && 
                product.getQuantity() > maxQuantity) {
                matches = false;
            }
            
            if (matches) {
                results.add(product);
            }
        }
        
        System.out.println("Found " + results.size() + " matching products");
        System.out.println("Total comparisons: " + comparisons);
        
        return results;
    }
    
    /**
     * Search for expiring soon products (priority <= 2)
     */
    public List<Product> findExpiringSoon(List<Product> products) {
        System.out.println("\n=== Find Expiring Soon Products ===");
        
        return searchByStatus(products, "Expiring Soon", Integer.MAX_VALUE);
    }
    
    /**
     * Search for low stock products (quantity < 10)
     */
    public List<Product> findLowStock(List<Product> products) {
        System.out.println("\n=== Find Low Stock Products ===");
        
        return searchByQuantityRange(products, 0, 9);
    }
    
    /**
     * Compare search algorithms performance
     */
    public void compareSearchAlgorithms(List<Product> products, String targetId, String targetName) {
        System.out.println("\n=== Search Algorithms Comparison ===");
        System.out.println("Dataset size: " + products.size());
        
        // Linear Search
        long startTime = System.nanoTime();
        Product linearResult = linearSearchById(products, targetId);
        long linearTime = System.nanoTime() - startTime;
        
        // Prepare for binary search
        List<Product> sortedByName = new ArrayList<>(products);
        Collections.sort(sortedByName, Comparator.comparing(Product::getName));
        
        // Binary Search
        startTime = System.nanoTime();
        Product binaryResult = binarySearchByName(sortedByName, targetName);
        long binaryTime = System.nanoTime() - startTime;
        
        System.out.println("\n=== Performance Results ===");
        System.out.println("Linear Search: " + (linearTime / 1000000.0) + " ms");
        System.out.println("Binary Search: " + (binaryTime / 1000000.0) + " ms");
        
        System.out.println("\n=== Algorithm Characteristics ===");
        System.out.println("Linear Search: Simple, works on unsorted data, O(n) time");
        System.out.println("Binary Search: Fast, requires sorted data, O(log n) time");
        
        if (linearResult != null && binaryResult != null) {
            System.out.println("\nBoth searches found products successfully!");
        }
    }
    
    /**
     * Inner Product class for searching operations
     */
    public static class Product {
        private String id;
        private String name;
        private String category;
        private int quantity;
        private String status;
        private int priority;
        private double price;
        private String supplier;
        
        // Constructors
        public Product() {}
        
        public Product(String id, String name, String category, int quantity, 
                      double price, String supplier) {
            this.id = id;
            this.name = name;
            this.category = category;
            this.quantity = quantity;
            this.price = price;
            this.supplier = supplier;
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
        
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        
        public int getPriority() { return priority; }
        public void setPriority(int priority) { this.priority = priority; }
        
        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }
        
        public String getSupplier() { return supplier; }
        public void setSupplier(String supplier) { this.supplier = supplier; }
        
        @Override
        public String toString() {
            return "Product{" +
                   "id='" + id + '\'' +
                   ", name='" + name + '\'' +
                   ", category='" + category + '\'' +
                   ", quantity=" + quantity +
                   ", status='" + status + '\'' +
                   ", priority=" + priority +
                   ", price=" + price +
                   ", supplier='" + supplier + '\'' +
                   '}';
        }
    }
}