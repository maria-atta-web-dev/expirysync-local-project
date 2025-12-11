package com.expirysync.dsa;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * PriorityExpiryQueue demonstrates Priority Queue operations for managing products by expiry urgency.
 * Priority Queue operations: offer(), poll(), peek(), isEmpty(), size()
 * Uses min-heap where lower priority number = higher urgency
 */
public class PriorityExpiryQueue {
    private PriorityQueue<Product> priorityQueue;
    private int maxSize;
    
    public PriorityExpiryQueue() {
        // Min-heap based on priority (lower number = higher priority)
        this.priorityQueue = new PriorityQueue<>(Comparator.comparingInt(Product::getPriority));
        this.maxSize = 100;
    }
    
    public PriorityExpiryQueue(int maxSize) {
        this.priorityQueue = new PriorityQueue<>(Comparator.comparingInt(Product::getPriority));
        this.maxSize = maxSize;
    }
    
    /**
     * Insert operation - Add product with priority
     * Time Complexity: O(log n) for heap insertion
     */
    public void insert(Product product) {
        if (priorityQueue.size() >= maxSize) {
            System.out.println("Priority queue is full! Removing lowest priority item.");
            removeLowestPriority(); // Custom operation to maintain size
        }
        
        // Calculate priority based on expiry
        int priority = calculatePriority(product.getExpiryDate());
        product.setPriority(priority);
        product.setStatus(getStatusFromPriority(priority));
        
        // Insert into priority queue (min-heap)
        priorityQueue.offer(product);
        
        System.out.println("Inserted into priority queue: " + product.getName());
        System.out.println("Priority: " + priority + " (" + product.getStatus() + ")");
        System.out.println("Queue size: " + priorityQueue.size());
        System.out.println("Most urgent: " + 
            (priorityQueue.isEmpty() ? "None" : priorityQueue.peek().getName()));
    }
    
    /**
     * Remove operation - Get and remove most urgent product
     * Time Complexity: O(log n) for heap extraction
     */
    public Product removeMostUrgent() {
        if (priorityQueue.isEmpty()) {
            System.out.println("Priority queue is empty! Nothing to remove.");
            return null;
        }
        
        Product mostUrgent = priorityQueue.poll();
        System.out.println("Removed most urgent product: " + mostUrgent.getName());
        System.out.println("Priority: " + mostUrgent.getPriority());
        System.out.println("Time complexity: O(log n) for heap rebalancing");
        
        return mostUrgent;
    }
    
    /**
     * Peek operation - View most urgent without removing
     * Time Complexity: O(1)
     */
    public Product peekMostUrgent() {
        if (priorityQueue.isEmpty()) {
            System.out.println("Priority queue is empty! Nothing to peek.");
            return null;
        }
        
        Product mostUrgent = priorityQueue.peek();
        System.out.println("Most urgent product: " + mostUrgent.getName());
        System.out.println("Priority: " + mostUrgent.getPriority());
        System.out.println("Days until expiry: " + 
            ChronoUnit.DAYS.between(LocalDate.now(), mostUrgent.getExpiryDate()));
        
        return mostUrgent;
    }
    
    /**
     * Update priority of a product
     * Time Complexity: O(n) to find and O(log n) to reinsert
     */
    public void updatePriority(String productId, LocalDate newExpiryDate) {
        if (priorityQueue.isEmpty()) {
            return;
        }
        
        System.out.println("Updating priority for product ID: " + productId);
        
        // Find the product (O(n) operation)
        Product foundProduct = null;
        for (Product product : priorityQueue) {
            if (product.getId().equals(productId)) {
                foundProduct = product;
                break;
            }
        }
        
        if (foundProduct != null) {
            // Remove and reinsert with new priority
            priorityQueue.remove(foundProduct);
            
            int newPriority = calculatePriority(newExpiryDate);
            foundProduct.setExpiryDate(newExpiryDate);
            foundProduct.setPriority(newPriority);
            foundProduct.setStatus(getStatusFromPriority(newPriority));
            
            priorityQueue.offer(foundProduct);
            
            System.out.println("Updated priority: " + newPriority);
            System.out.println("New status: " + foundProduct.getStatus());
        } else {
            System.out.println("Product not found in priority queue");
        }
    }
    
    /**
     * Get all products sorted by priority
     */
    public PriorityQueue<Product> getAllProducts() {
        return new PriorityQueue<>(priorityQueue);
    }
    
    /**
     * Get products by priority range
     */
    public PriorityQueue<Product> getProductsByPriorityRange(int minPriority, int maxPriority) {
        PriorityQueue<Product> result = new PriorityQueue<>(Comparator.comparingInt(Product::getPriority));
        
        for (Product product : priorityQueue) {
            if (product.getPriority() >= minPriority && product.getPriority() <= maxPriority) {
                result.offer(product);
            }
        }
        
        System.out.println("Found " + result.size() + " products in priority range " + 
                          minPriority + "-" + maxPriority);
        return result;
    }
    
    /**
     * Check if queue is empty
     */
    public boolean isEmpty() {
        return priorityQueue.isEmpty();
    }
    
    /**
     * Get current queue size
     */
    public int size() {
        return priorityQueue.size();
    }
    
    /**
     * Clear the queue
     */
    public void clear() {
        priorityQueue.clear();
        System.out.println("Priority queue cleared");
    }
    
    /**
     * Get heap structure visualization
     */
    public void printHeapStructure() {
        if (priorityQueue.isEmpty()) {
            System.out.println("Heap is empty");
            return;
        }
        
        System.out.println("\n=== Priority Queue Heap Structure ===");
        System.out.println("Size: " + priorityQueue.size());
        
        // Convert to array for heap visualization
        Object[] heapArray = priorityQueue.toArray();
        
        // Print as binary heap
        int height = (int) (Math.log(heapArray.length) / Math.log(2));
        for (int level = 0; level <= height; level++) {
            int start = (int) Math.pow(2, level) - 1;
            int end = Math.min((int) Math.pow(2, level + 1) - 1, heapArray.length);
            
            System.out.print("Level " + level + ": ");
            for (int i = start; i < end; i++) {
                Product p = (Product) heapArray[i];
                System.out.print(p.getPriority() + "(" + p.getName().charAt(0) + ") ");
            }
            System.out.println();
        }
    }
    
    // Private helper methods
    private int calculatePriority(LocalDate expiryDate) {
        LocalDate today = LocalDate.now();
        long daysUntilExpiry = ChronoUnit.DAYS.between(today, expiryDate);
        
        if (daysUntilExpiry < 0) {
            return 0; // Expired - highest priority
        } else if (daysUntilExpiry <= 1) {
            return 1; // Expiring today or tomorrow
        } else if (daysUntilExpiry <= 3) {
            return 2; // Expiring in 2-3 days
        } else if (daysUntilExpiry <= 7) {
            return 3; // Expiring in 4-7 days
        } else if (daysUntilExpiry <= 15) {
            return 4; // Expiring in 8-15 days
        } else if (daysUntilExpiry <= 30) {
            return 5; // Expiring in 16-30 days
        } else {
            return 6; // Healthy - lowest priority
        }
    }
    
    private String getStatusFromPriority(int priority) {
        switch (priority) {
            case 0: return "Expired";
            case 1: return "Critical";
            case 2: return "Urgent";
            case 3: return "High";
            case 4: return "Medium";
            case 5: return "Low";
            case 6: return "Healthy";
            default: return "Unknown";
        }
    }
    
    private void removeLowestPriority() {
        if (priorityQueue.isEmpty()) {
            return;
        }
        
        // Find product with highest priority number (lowest urgency)
        Product lowestPriority = null;
        int maxPriority = Integer.MIN_VALUE;
        
        for (Product product : priorityQueue) {
            if (product.getPriority() > maxPriority) {
                maxPriority = product.getPriority();
                lowestPriority = product;
            }
        }
        
        if (lowestPriority != null) {
            priorityQueue.remove(lowestPriority);
            System.out.println("Removed lowest priority product: " + lowestPriority.getName());
            System.out.println("Priority: " + lowestPriority.getPriority());
        }
    }
    
    /**
     * Inner Product class for priority queue operations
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
        
        // Constructors, getters, setters similar to previous classes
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