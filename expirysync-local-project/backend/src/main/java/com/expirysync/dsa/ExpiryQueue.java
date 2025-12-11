package com.expirysync.dsa;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.LinkedList;
import java.util.Queue;

/**
 * ExpiryQueue demonstrates Queue (FIFO) operations for managing products by expiry date.
 * Queue operations: enqueue(), dequeue(), peek(), isEmpty(), size()
 */
public class ExpiryQueue {
    private Queue<Product> productQueue;
    private int maxSize;
    
    public ExpiryQueue() {
        this.productQueue = new LinkedList<>();
        this.maxSize = 100;
    }
    
    public ExpiryQueue(int maxSize) {
        this.productQueue = new LinkedList<>();
        this.maxSize = maxSize;
    }
    
    /**
     * Enqueue operation - Add product to end of queue
     * Time Complexity: O(1)
     */
    public void enqueue(Product product) {
        if (productQueue.size() >= maxSize) {
            System.out.println("Queue is full! Cannot enqueue more products.");
            return;
        }
        productQueue.offer(product);
        updateProductStatus(product);
        System.out.println("Enqueued: " + product.getName());
        System.out.println("Queue size: " + productQueue.size());
    }
    
    /**
     * Dequeue operation - Remove and return front product from queue
     * Time Complexity: O(1)
     */
    public Product dequeue() {
        if (productQueue.isEmpty()) {
            System.out.println("Queue is empty! Cannot dequeue.");
            return null;
        }
        Product dequeuedProduct = productQueue.poll();
        System.out.println("Dequeued: " + dequeuedProduct.getName());
        System.out.println("Remaining in queue: " + productQueue.size());
        return dequeuedProduct;
    }
    
    /**
     * Peek operation - View front product without removing
     * Time Complexity: O(1)
     */
    public Product peekNext() {
        if (productQueue.isEmpty()) {
            System.out.println("Queue is empty! Nothing to peek.");
            return null;
        }
        Product nextProduct = productQueue.peek();
        System.out.println("Next in queue: " + nextProduct.getName());
        long days = ChronoUnit.DAYS.between(LocalDate.now(), nextProduct.getExpiryDate());
        System.out.println("Days until expiry: " + days);
        return nextProduct;
    }
    
    public boolean isEmpty() { return productQueue.isEmpty(); }
    public int size() { return productQueue.size(); }
    public void clear() { productQueue.clear(); System.out.println("Queue cleared"); }
    
    private void updateProductStatus(Product product) {
        LocalDate today = LocalDate.now();
        long daysUntilExpiry = ChronoUnit.DAYS.between(today, product.getExpiryDate());
        if (daysUntilExpiry < 0) product.setStatus("Expired");
        else if (daysUntilExpiry <= 7) product.setStatus("Expiring Soon");
        else product.setStatus("Healthy");
    }
    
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
        
        public Product() {}
        public Product(String id, String name, String category, int quantity,
                      LocalDate expiryDate, double price, String supplier) {
            this.id = id; this.name = name; this.category = category;
            this.quantity = quantity; this.expiryDate = expiryDate;
            this.price = price; this.supplier = supplier;
        }
        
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
    }
}