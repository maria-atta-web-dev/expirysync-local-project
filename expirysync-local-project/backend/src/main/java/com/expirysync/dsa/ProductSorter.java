// backend/src/main/java/com/expirysync/dsa/ProductSorter.java
package com.expirysync.dsa;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * ProductSorter demonstrates various sorting algorithms for inventory management.
 * Includes: Quick Sort, Merge Sort, Bubble Sort, and built-in Java sorts
 */
public class ProductSorter {
    
    /**
     * Quick Sort implementation for sorting products by expiry date
     * Time Complexity: O(n log n) average, O(n²) worst case
     * Space Complexity: O(log n) for recursion stack
     */
    public List<Product> quickSortByExpiry(List<Product> products) {
        System.out.println("\n=== Quick Sort Algorithm ===");
        System.out.println("Input size: " + products.size());
        System.out.println("Sorting by expiry date...");
        
        if (products.size() <= 1) {
            System.out.println("Array too small, returning as is");
            return new ArrayList<>(products);
        }
        
        List<Product> sorted = new ArrayList<>(products);
        quickSort(sorted, 0, sorted.size() - 1);
        
        System.out.println("Quick Sort completed!");
        System.out.println("Time Complexity: O(n log n) average");
        System.out.println("Space Complexity: O(log n) recursive calls");
        
        return sorted;
    }
    
    private void quickSort(List<Product> products, int low, int high) {
        if (low < high) {
            // Partition the array
            int partitionIndex = partition(products, low, high);
            
            System.out.println("Partition index: " + partitionIndex);
            System.out.println("Left subarray: " + low + " to " + (partitionIndex - 1));
            System.out.println("Right subarray: " + (partitionIndex + 1) + " to " + high);
            
            // Recursively sort elements before and after partition
            quickSort(products, low, partitionIndex - 1);
            quickSort(products, partitionIndex + 1, high);
        }
    }
    
    private int partition(List<Product> products, int low, int high) {
        // Choose pivot (last element)
        Product pivot = products.get(high);
        System.out.println("Pivot element: " + pivot.getName() + 
                          " (Expiry: " + pivot.getExpiryDate() + ")");
        
        int i = low - 1; // Index of smaller element
        
        for (int j = low; j < high; j++) {
            // Compare expiry dates
            if (products.get(j).getExpiryDate()
                    .compareTo(pivot.getExpiryDate()) <= 0) {
                i++;
                
                // Swap products[i] and products[j]
                Product temp = products.get(i);
                products.set(i, products.get(j));
                products.set(j, temp);
                
                System.out.println("Swap: " + products.get(i).getName() + 
                                 " ↔ " + products.get(j).getName());
            }
        }
        
        // Swap pivot to correct position
        Product temp = products.get(i + 1);
        products.set(i + 1, products.get(high));
        products.set(high, temp);
        
        System.out.println("Pivot placed at index: " + (i + 1));
        
        return i + 1;
    }
    
    /**
     * Merge Sort implementation for sorting products by priority
     * Time Complexity: O(n log n) always
     * Space Complexity: O(n) for temporary array
     */
    public List<Product> mergeSortByPriority(List<Product> products) {
        System.out.println("\n=== Merge Sort Algorithm ===");
        System.out.println("Input size: " + products.size());
        System.out.println("Sorting by priority...");
        
        if (products.size() <= 1) {
            return new ArrayList<>(products);
        }
        
        List<Product> sorted = new ArrayList<>(products);
        mergeSort(sorted, 0, sorted.size() - 1);
        
        System.out.println("Merge Sort completed!");
        System.out.println("Time Complexity: O(n log n) guaranteed");
        System.out.println("Space Complexity: O(n) for temporary arrays");
        
        return sorted;
    }
    
    private void mergeSort(List<Product> products, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            
            System.out.println("Dividing: [" + left + "..." + right + 
                             "] into [" + left + "..." + mid + 
                             "] and [" + (mid + 1) + "..." + right + "]");
            
            // Recursively sort both halves
            mergeSort(products, left, mid);
            mergeSort(products, mid + 1, right);
            
            // Merge the sorted halves
            merge(products, left, mid, right);
        }
    }
    
    private void merge(List<Product> products, int left, int mid, int right) {
        System.out.println("Merging: [" + left + "..." + mid + 
                         "] and [" + (mid + 1) + "..." + right + "]");
        
        // Create temporary arrays
        int n1 = mid - left + 1;
        int n2 = right - mid;
        
        List<Product> leftArray = new ArrayList<>(n1);
        List<Product> rightArray = new ArrayList<>(n2);
        
        // Copy data to temporary arrays
        for (int i = 0; i < n1; i++) {
            leftArray.add(products.get(left + i));
        }
        for (int j = 0; j < n2; j++) {
            rightArray.add(products.get(mid + 1 + j));
        }
        
        // Merge temporary arrays back
        int i = 0, j = 0, k = left;
        
        while (i < n1 && j < n2) {
            if (leftArray.get(i).getPriority() <= rightArray.get(j).getPriority()) {
                products.set(k, leftArray.get(i));
                i++;
            } else {
                products.set(k, rightArray.get(j));
                j++;
            }
            k++;
        }
        
        // Copy remaining elements
        while (i < n1) {
            products.set(k, leftArray.get(i));
            i++;
            k++;
        }
        
        while (j < n2) {
            products.set(k, rightArray.get(j));
            j++;
            k++;
        }
        
        System.out.println("Merge completed for range [" + left + "..." + right + "]");
    }
    
    /**
     * Bubble Sort implementation (for educational purposes)
     * Time Complexity: O(n²)
     * Space Complexity: O(1)
     */
    public List<Product> bubbleSortByQuantity(List<Product> products) {
        System.out.println("\n=== Bubble Sort Algorithm ===");
        System.out.println("Input size: " + products.size());
        System.out.println("Sorting by quantity...");
        
        List<Product> sorted = new ArrayList<>(products);
        int n = sorted.size();
        int swaps = 0;
        
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            
            for (int j = 0; j < n - i - 1; j++) {
                if (sorted.get(j).getQuantity() > sorted.get(j + 1).getQuantity()) {
                    // Swap products[j] and products[j+1]
                    Product temp = sorted.get(j);
                    sorted.set(j, sorted.get(j + 1));
                    sorted.set(j + 1, temp);
                    
                    swapped = true;
                    swaps++;
                    
                    System.out.println("Swap " + swaps + ": " + 
                                     sorted.get(j).getName() + " ↔ " + 
                                     sorted.get(j + 1).getName());
                }
            }
            
            // If no swaps occurred, array is sorted
            if (!swapped) {
                System.out.println("Early termination at pass " + (i + 1));
                break;
            }
        }
        
        System.out.println("Bubble Sort completed!");
        System.out.println("Total swaps: " + swaps);
        System.out.println("Time Complexity: O(n²) worst case");
        System.out.println("Space Complexity: O(1) in-place");
        
        return sorted;
    }
    
    /**
     * Built-in Java sort using Collections.sort()
     * Time Complexity: O(n log n) - uses TimSort (modified Merge Sort)
     */
    public List<Product> javaSortByName(List<Product> products) {
        System.out.println("\n=== Java Built-in Sort (Collections.sort) ===");
        System.out.println("Input size: " + products.size());
        System.out.println("Sorting by product name...");
        
        List<Product> sorted = new ArrayList<>(products);
        
        // Using Comparator for natural ordering
        Collections.sort(sorted, Comparator.comparing(Product::getName));
        
        System.out.println("Java Sort completed!");
        System.out.println("Algorithm: TimSort (hybrid of Merge Sort and Insertion Sort)");
        System.out.println("Time Complexity: O(n log n)");
        
        return sorted;
    }
    
    /**
     * Sort by multiple criteria (expiry date, then priority, then quantity)
     */
    public List<Product> sortByMultipleCriteria(List<Product> products) {
        System.out.println("\n=== Multi-criteria Sort ===");
        System.out.println("Sorting by: Expiry Date → Priority → Quantity");
        
        List<Product> sorted = new ArrayList<>(products);
        
        // Using Comparator chaining
        Collections.sort(sorted,
            Comparator.comparing(Product::getExpiryDate)
                     .thenComparingInt(Product::getPriority)
                     .thenComparingInt(Product::getQuantity)
        );
        
        System.out.println("Multi-criteria sort completed!");
        System.out.println("Primary: Expiry Date (ascending)");
        System.out.println("Secondary: Priority (ascending)");
        System.out.println("Tertiary: Quantity (ascending)");
        
        return sorted;
    }
    
    /**
     * Sort products that are expiring soon (priority <= 2)
     */
    public List<Product> sortUrgentProducts(List<Product> products) {
        System.out.println("\n=== Sorting Urgent Products ===");
        
        // Filter urgent products
        List<Product> urgentProducts = new ArrayList<>();
        for (Product product : products) {
            if (product.getPriority() <= 2) {
                urgentProducts.add(product);
            }
        }
        
        System.out.println("Found " + urgentProducts.size() + " urgent products");
        
        // Sort by priority (most urgent first)
        Collections.sort(urgentProducts, Comparator.comparingInt(Product::getPriority));
        
        return urgentProducts;
    }
    
    /**
     * Compare sorting algorithms performance
     */
    public void compareSortingAlgorithms(List<Product> products) {
        System.out.println("\n=== Sorting Algorithms Comparison ===");
        System.out.println("Dataset size: " + products.size());
        
        // Quick Sort
        long startTime = System.nanoTime();
        quickSortByExpiry(products);
        long quickSortTime = System.nanoTime() - startTime;
        
        // Merge Sort
        startTime = System.nanoTime();
        mergeSortByPriority(products);
        long mergeSortTime = System.nanoTime() - startTime;
        
        // Bubble Sort
        startTime = System.nanoTime();
        bubbleSortByQuantity(products);
        long bubbleSortTime = System.nanoTime() - startTime;
        
        // Java Built-in Sort
        startTime = System.nanoTime();
        javaSortByName(products);
        long javaSortTime = System.nanoTime() - startTime;
        
        System.out.println("\n=== Performance Results ===");
        System.out.println("Quick Sort: " + (quickSortTime / 1000000.0) + " ms");
        System.out.println("Merge Sort: " + (mergeSortTime / 1000000.0) + " ms");
        System.out.println("Bubble Sort: " + (bubbleSortTime / 1000000.0) + " ms");
        System.out.println("Java Sort: " + (javaSortTime / 1000000.0) + " ms");
        
        System.out.println("\n=== Algorithm Characteristics ===");
        System.out.println("Quick Sort: Fast average case, O(n log n), in-place");
        System.out.println("Merge Sort: Stable, O(n log n) guaranteed, requires O(n) space");
        System.out.println("Bubble Sort: Simple but slow, O(n²), good for small datasets");
        System.out.println("Java Sort: Optimized TimSort, adaptive and stable");
    }
    
    /**
     * Inner Product class for sorting operations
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
        public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }
        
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
                   ", expiryDate=" + expiryDate +
                   ", status='" + status + '\'' +
                   ", priority=" + priority +
                   ", price=" + price +
                   ", supplier='" + supplier + '\'' +
                   '}';
        }
    }
}