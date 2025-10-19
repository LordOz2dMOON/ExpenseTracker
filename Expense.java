// Expense.java
public class Expense {
    private static int idCounter = 1;
    
    private int id;
    private String description;
    private double amount;
    private Category category;
    private String date;
    
    // Constructor
    public Expense(String description, double amount, Category category, String date) {
        this.id = idCounter++;
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }
    
    // Constructor for loading from file (with specific ID)
    public Expense(int id, String description, double amount, Category category, String date) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.date = date;
        
        // Update counter if necessary
        if (id >= idCounter) {
            idCounter = id + 1;
        }
    }
    
    // Getters
    public int getId() {
        return id;
    }
    
    public String getDescription() {
        return description;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public Category getCategory() {
        return category;
    }
    
    public String getDate() {
        return date;
    }
    
    // Setters
    public void setDescription(String description) {
        this.description = description;
    }
    
    public void setAmount(double amount) {
        if (amount >= 0) {
            this.amount = amount;
        }
    }
    
    public void setCategory(Category category) {
        this.category = category;
    }
    
    public void setDate(String date) {
        this.date = date;
    }
    
    // Check if expense is from a specific month
    public boolean isFromMonth(String yearMonth) {
        return date.startsWith(yearMonth);
    }
    
    // Convert to CSV format for file storage
    public String toCSV() {
        return String.format("%d,%s,%.2f,%s,%s", 
                           id, description, amount, category, date);
    }
    
    // Create Expense from CSV string
    public static Expense fromCSV(String csvLine) {
        String[] parts = csvLine.split(",");
        if (parts.length != 5) {
            return null;
        }
        
        try {
            int id = Integer.parseInt(parts[0]);
            String description = parts[1];
            double amount = Double.parseDouble(parts[2]);
            Category category = Category.valueOf(parts[3]);
            String date = parts[4];
            
            return new Expense(id, description, amount, category, date);
        } catch (Exception e) {
            return null;
        }
    }
    
    @Override
    public String toString() {
        return String.format("Expense[ID=%d, Date=%s, Amount=$%.2f, Category=%s, Desc=%s]",
                           id, date, amount, category, description);
    }
}