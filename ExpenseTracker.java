// ExpenseTracker.java
import java.io.*;
import java.util.*;

public class ExpenseTracker implements Savable {
    private ArrayList<Expense> expenses;
    private static final String DATA_FILE = "expenses.csv";
    
    // Constructor
    public ExpenseTracker() {
        this.expenses = new ArrayList<>();
    }
    
    // Add a new expense
    public void addExpense(Expense expense) {
        if (expense != null) {
            expenses.add(expense);
        }
    }
    
    // Get all expenses
    public List<Expense> getAllExpenses() {
        return new ArrayList<>(expenses);
    }
    
    // Delete expense by ID
    public boolean deleteExpense(int id) {
        for (int i = 0; i < expenses.size(); i++) {
            if (expenses.get(i).getId() == id) {
                expenses.remove(i);
                return true;
            }
        }
        return false;
    }
    
    // Get expenses by category
    public Map<Category, List<Expense>> getExpensesByCategory() {
        Map<Category, List<Expense>> categoryMap = new HashMap<>();
        
        for (Expense expense : expenses) {
            Category cat = expense.getCategory();
            if (!categoryMap.containsKey(cat)) {
                categoryMap.put(cat, new ArrayList<>());
            }
            categoryMap.get(cat).add(expense);
        }
        
        return categoryMap;
    }
    
    // Get expenses for a specific month
    public List<Expense> getExpensesByMonth(String yearMonth) {
        List<Expense> monthlyExpenses = new ArrayList<>();
        
        for (Expense expense : expenses) {
            if (expense.isFromMonth(yearMonth)) {
                monthlyExpenses.add(expense);
            }
        }
        
        return monthlyExpenses;
    }
    
    // Calculate total expenses
    public double getTotalExpenses() {
        double total = 0;
        for (Expense expense : expenses) {
            total += expense.getAmount();
        }
        return total;
    }
    
    // Calculate total by category
    public double getTotalByCategory(Category category) {
        double total = 0;
        for (Expense expense : expenses) {
            if (expense.getCategory() == category) {
                total += expense.getAmount();
            }
        }
        return total;
    }
    
    // Get spending insights
    public SpendingInsights getSpendingInsights() {
        return new SpendingInsights(expenses);
    }
    
    // Implement Savable interface
    @Override
    public void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_FILE))) {
            // Write header
            writer.println("ID,Description,Amount,Category,Date");
            
            // Write each expense
            for (Expense expense : expenses) {
                writer.println(expense.toCSV());
            }
            
            System.out.println("Data saved to " + DATA_FILE);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
    
    @Override
    public void loadFromFile() {
        File file = new File(DATA_FILE);
        
        if (!file.exists()) {
            System.out.println("No existing data file found. Starting fresh.");
            return;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(DATA_FILE))) {
            String line;
            boolean isFirstLine = true;
            int loadedCount = 0;
            
            while ((line = reader.readLine()) != null) {
                // Skip header
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }
                
                Expense expense = Expense.fromCSV(line);
                if (expense != null) {
                    expenses.add(expense);
                    loadedCount++;
                }
            }
            
            if (loadedCount > 0) {
                System.out.println("Loaded " + loadedCount + " expenses from file.\n");
            }
            
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}