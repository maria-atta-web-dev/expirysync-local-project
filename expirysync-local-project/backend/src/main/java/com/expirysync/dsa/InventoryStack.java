// backend/src/main/java/com/expirysync/dsa/InventoryStack.java
package com.expirysync.dsa;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Stack;

/**
 * InventoryStack demonstrates Stack (LIFO) operations for managing recent product additions.
 * Stack operations: push(), pop(), peek(), isEmpty(), size()
 */
public class InventoryStack {
    private Stack<Product> productStack;
    private int maxSize;
    
    public InventoryStack() {
        this.productStack = new Stack<>();
        this.maxSize = 100; // Maximum stack size
    }
    
    public InventoryStack(int maxSize) {
        this.productStack = new Stack<>();
        this.maxSize = maxSize;
    }
    
    /**
     * Push operation - Add product to top of stack
     * Time Complexity: O(1)
     */
    public void push(Product product) {
        if (productStack.size() >= maxSize) {
            System.out.println("Stack is full! Removing oldest product to make space.");
            removeOldest(); // Custom operation to maintain size limit
        }
        
        productStack.push(product);
        updateProductStatus(product);
        
        System.out.println("Pushed to stack: " + product.getName());
        System.out.println("Stack size: " + productStack.size());
        System.out.println("Top item: " + (productStack.isEmpty() ? "None" : productStack.peek().getName()));
    }
    
    /**
     * Pop operation - Remove and return top product from stack
     * Time Complexity: O(1)
     */
    public Product pop() {
        if (productStack.isEmpty()) {
            System.out.println("Stack is empty! Cannot pop.");
            return null;
        }
        
        Product poppedProduct = productStack.pop();
        System.out.println("Popped from stack: " + poppedProduct.getName());
        System.out.println("Remaining items: " + productStack.size());
        
        return poppedProduct;
    }
    
    /**
     * Peek operation - View top product without removing
     * Time Complexity: O(1)
     */
    public Product peek() {
        if (productStack.isEmpty()) {
            System.out.println("Stack is empty! Nothing to peek.");
            return null;
        }
        
        Product topProduct = productStack.peek();
        System.out.println("Top product: " + topProduct.getName());
        System.out.println("Days until expiry: " + 
            ChronoUnit.DAYS.between(LocalDate.now(), topProduct.getExpiryDate()));
        
        return topProduct;
    }
    
    /**
     * Search operation - Find product in stack
     * Time Complexity: O(n) - Stacks don't support efficient search
     */
    public Product search(String productId) {
        if (productStack.isEmpty()) {
            return null;
        }
        
        System.out.println("Searching for product ID: " + productId);
        System.out.println("Stack search requires linear traversal...");
        
        // Since Stack doesn't have built-in search, we need to traverse
        for (int i = productStack.size() - 1; i >= 0; i--) {
            Product product = productStack.get(i);
            if (product.getId().equals(productId)) {
                System.out.println("Found product at position " + (productStack.size() - i) + " from top");
                System.out.println("Product: " + product.getName());
                return product;
            }
        }
        
        System.out.println("Product not found in stack");
        return null;
    }
    
    /**
     * Get all products in stack (for display purposes)
     */
    public Stack<Product> getAllProducts() {
        return productStack;
    }
    
    /**
     * Get recent products (last N items)
     */
    public Stack<Product> getRecentProducts(int count) {
        Stack<Product> recent = new Stack<>();
        int limit = Math.min(count, productStack.size());
        
        for (int i = productStack.size() - 1; i >= productStack.size() - limit; i--) {
            recent.push(productStack.get(i));
        }
        
        return recent;
    }
    
    /**
     * Check if stack is empty
     */
    public boolean isEmpty() {
        return productStack.isEmpty();
    }
    
    /**
     * Get current stack size
     */
    public int size() {
        return productStack.size();
    }
    
    /**
     * Clear the stack
     */
    public void clear() {
        productStack.clear();
        System.out.println("Stack cleared");
    }
    
    // Private helper methods
    private void updateProductStatus(Product product) {
        LocalDate today = LocalDate.now();
        long daysUntilExpiry = ChronoUnit.DAYS.between(today, product.getExpiryDate());
        
        if (daysUntilExpiry < 0) {
            product.setStatus("Expired");
            product.setPriority(0);
        } else if (daysUntilExpiry <= 7) {
            product.setStatus("Expiring Soon");
            product.setPriority(1);
        } else {
            product.setStatus("Healthy");
            product.setPriority(2);
        }
        
        System.out.println("Product status updated: " + product.getStatus());
    }
    
    private void removeOldest() {
        if (!productStack.isEmpty()) {
            // In a stack, oldest is at the bottom
            // We need to create a temporary stack to access bottom
            Stack<Product> tempStack = new Stack<>();
            
            // Pop all elements except last one
            while (productStack.size() > 1) {
                tempStack.push(productStack.pop());
            }
            
            // Remove the last element (oldest)
            Product removed = productStack.pop();
            System.out.println("Removed oldest product: " + removed.getName());
            
            // Push back all elements
            while (!tempStack.isEmpty()) {
                productStack.push(tempStack.pop());
            }
        }
    }
    
    /**
     * Inner Product class for stack operations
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