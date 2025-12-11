@echo off
echo Setting up ExpirySync Backend...

REM Navigate to Java source directory
cd /d "c:\Users\DELL\expirysync-local-project\backend\src\main\java"

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo Java is not installed or not in PATH!
    echo Please install JDK 8 or higher.
    pause
    exit /b 1
)

REM Clean up duplicate files
echo Checking for duplicate files...
if exist "com\expirysync\dsa\PriorityExpiryQueue.java" (
    echo Found PriorityExpiryQueue.java - keeping this one
)
if exist "com\expirysync\dsa\ExpiryQueue.java" (
    echo Found ExpiryQueue.java - checking contents...
    REM Let's rename it properly
    ren "com\expirysync\dsa\ExpiryQueue.java" "ExpiryQueue_OLD.java"
    echo Renamed to ExpiryQueue_OLD.java for backup
)

REM Check if we need to create ExpiryQueue.java
if not exist "com\expirysync\dsa\ExpiryQueue.java" (
    echo Creating proper ExpiryQueue.java...
    echo // ExpiryQueue implementation > "com\expirysync\dsa\ExpiryQueue.java"
    echo package com.expirysync.dsa; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo. >> "com\expirysync\dsa\ExpiryQueue.java"
    echo import java.time.LocalDate; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo import java.time.temporal.ChronoUnit; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo import java.util.LinkedList; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo import java.util.Queue; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo. >> "com\expirysync\dsa\ExpiryQueue.java"
    echo /** >> "com\expirysync\dsa\ExpiryQueue.java"
    echo  * ExpiryQueue demonstrates Queue (FIFO) operations for managing products by expiry date. >> "com\expirysync\dsa\ExpiryQueue.java"
    echo  * Queue operations: enqueue(), dequeue(), peek(), isEmpty(), size() >> "com\expirysync\dsa\ExpiryQueue.java"
    echo  */ >> "com\expirysync\dsa\ExpiryQueue.java"
    echo public class ExpiryQueue { >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     private Queue^<Product^> productQueue; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     private int maxSize; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo. >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     public ExpiryQueue() { >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         this.productQueue = new LinkedList^<^>(); >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         this.maxSize = 100; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo. >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     public ExpiryQueue(int maxSize) { >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         this.productQueue = new LinkedList^<^>(); >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         this.maxSize = maxSize; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo. >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     /** >> "com\expirysync\dsa\ExpiryQueue.java"
    echo      * Enqueue operation - Add product to end of queue >> "com\expirysync\dsa\ExpiryQueue.java"
    echo      * Time Complexity: O(1) >> "com\expirysync\dsa\ExpiryQueue.java"
    echo      */ >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     public void enqueue(Product product) { >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         if (productQueue.size() ^>= maxSize) { >> "com\expirysync\dsa\ExpiryQueue.java"
    echo             System.out.println("Queue is full! Cannot enqueue more products."); >> "com\expirysync\dsa\ExpiryQueue.java"
    echo             return; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         productQueue.offer(product); >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         updateProductStatus(product); >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         System.out.println("Enqueued: " + product.getName()); >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         System.out.println("Queue size: " + productQueue.size()); >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo. >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     /** >> "com\expirysync\dsa\ExpiryQueue.java"
    echo      * Dequeue operation - Remove and return front product from queue >> "com\expirysync\dsa\ExpiryQueue.java"
    echo      * Time Complexity: O(1) >> "com\expirysync\dsa\ExpiryQueue.java"
    echo      */ >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     public Product dequeue() { >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         if (productQueue.isEmpty()) { >> "com\expirysync\dsa\ExpiryQueue.java"
    echo             System.out.println("Queue is empty! Cannot dequeue."); >> "com\expirysync\dsa\ExpiryQueue.java"
    echo             return null; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         Product dequeuedProduct = productQueue.poll(); >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         System.out.println("Dequeued: " + dequeuedProduct.getName()); >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         System.out.println("Remaining in queue: " + productQueue.size()); >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         return dequeuedProduct; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo. >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     /** >> "com\expirysync\dsa\ExpiryQueue.java"
    echo      * Peek operation - View front product without removing >> "com\expirysync\dsa\ExpiryQueue.java"
    echo      * Time Complexity: O(1) >> "com\expirysync\dsa\ExpiryQueue.java"
    echo      */ >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     public Product peekNext() { >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         if (productQueue.isEmpty()) { >> "com\expirysync\dsa\ExpiryQueue.java"
    echo             System.out.println("Queue is empty! Nothing to peek."); >> "com\expirysync\dsa\ExpiryQueue.java"
    echo             return null; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         Product nextProduct = productQueue.peek(); >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         System.out.println("Next in queue: " + nextProduct.getName()); >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         long days = ChronoUnit.DAYS.between(LocalDate.now(), nextProduct.getExpiryDate()); >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         System.out.println("Days until expiry: " + days); >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         return nextProduct; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo. >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     public boolean isEmpty() { return productQueue.isEmpty(); } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     public int size() { return productQueue.size(); } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     public void clear() { productQueue.clear(); System.out.println("Queue cleared"); } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo. >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     private void updateProductStatus(Product product) { >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         LocalDate today = LocalDate.now(); >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         long daysUntilExpiry = ChronoUnit.DAYS.between(today, product.getExpiryDate()); >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         if (daysUntilExpiry < 0) product.setStatus("Expired"); >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         else if (daysUntilExpiry <= 7) product.setStatus("Expiring Soon"); >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         else product.setStatus("Healthy"); >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo. >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     public static class Product { >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         private String id; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         private String name; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         private String category; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         private int quantity; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         private LocalDate expiryDate; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         private String status; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         private int priority; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         private double price; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         private String supplier; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo. >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         public Product() {} >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         public Product(String id, String name, String category, int quantity, >> "com\expirysync\dsa\ExpiryQueue.java"
    echo                       LocalDate expiryDate, double price, String supplier) { >> "com\expirysync\dsa\ExpiryQueue.java"
    echo             this.id = id; this.name = name; this.category = category; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo             this.quantity = quantity; this.expiryDate = expiryDate; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo             this.price = price; this.supplier = supplier; >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo. >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         public String getId() { return id; } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         public void setId(String id) { this.id = id; } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         public String getName() { return name; } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         public void setName(String name) { this.name = name; } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         public String getCategory() { return category; } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         public void setCategory(String category) { this.category = category; } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         public int getQuantity() { return quantity; } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         public void setQuantity(int quantity) { this.quantity = quantity; } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         public LocalDate getExpiryDate() { return expiryDate; } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         public String getStatus() { return status; } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         public void setStatus(String status) { this.status = status; } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         public int getPriority() { return priority; } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         public void setPriority(int priority) { this.priority = priority; } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         public double getPrice() { return price; } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         public void setPrice(double price) { this.price = price; } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         public String getSupplier() { return supplier; } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo         public void setSupplier(String supplier) { this.supplier = supplier; } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo     } >> "com\expirysync\dsa\ExpiryQueue.java"
    echo } >> "com\expirysync\dsa\ExpiryQueue.java"
)

REM Clean previous compilations
echo Cleaning previous builds...
if exist "com\expirysync\dsa\*.class" del "com\expirysync\dsa\*.class"
if exist "com\expirysync\api\*.class" del "com\expirysync\api\*.class"

REM Compile all Java files
echo Compiling Java files...
javac com\expirysync\dsa\*.java com\expirysync\api\*.java

if errorlevel 1 (
    echo Compilation failed! Check for errors above.
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo ========================================
echo Running ExpirySync DSA Backend Simulator
echo ========================================
echo.
java com.expirysync.api.DSASimulator

echo.
pause