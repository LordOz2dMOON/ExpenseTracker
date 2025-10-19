// SpendingInsights.java
import java.util.*;

public class SpendingInsights {
    private List<Expense> expenses;
    private double totalExpenses;
    private double averageExpense;
    private double highestExpense;
    private double lowestExpense;
    private Category topCategory;
    private Map<Category, Double> categoryTotals;
    
    // Constructor - performs all analysis
    public SpendingInsights(List<Expense> expenses) {
        this.expenses = expenses;
        this.categoryTotals = new HashMap<>();
        analyzeExpenses();
    }
    
    // Analyze all expenses and calculate insights
    private void analyzeExpenses() {
        if (expenses.isEmpty()) {
            totalExpenses = 0;
            averageExpense = 0;
            highestExpense = 0;
            lowestExpense = 0;
            topCategory = null;
            return;
        }
        
        // Initialize values
        totalExpenses = 0;
        highestExpense = Double.MIN_VALUE;
        lowestExpense = Double.MAX_VALUE;
        
        // Calculate totals and find highest/lowest
        for (Expense expense : expenses) {
            double amount = expense.getAmount();
            totalExpenses += amount;
            
            if (amount > highestExpense) {
                highestExpense = amount;
            }
            
            if (amount < lowestExpense) {
                lowestExpense = amount;
            }
            
            // Track category totals
            Category cat = expense.getCategory();
            categoryTotals.put(cat, categoryTotals.getOrDefault(cat, 0.0) + amount);
        }
        
        // Calculate average
        averageExpense = totalExpenses / expenses.size();
        
        // Find top spending category
        topCategory = findTopCategory();
    }
    
    // Find the category with highest spending
    private Category findTopCategory() {
        if (categoryTotals.isEmpty()) {
            return null;
        }
        
        Category top = null;
        double maxAmount = 0;
        
        for (Map.Entry<Category, Double> entry : categoryTotals.entrySet()) {
            if (entry.getValue() > maxAmount) {
                maxAmount = entry.getValue();
                top = entry.getKey();
            }
        }
        
        return top;
    }
    
    // Get percentage of each category
    public Map<Category, Double> getCategoryPercentages() {
        Map<Category, Double> percentages = new HashMap<>();
        
        if (totalExpenses == 0) {
            return percentages;
        }
        
        for (Map.Entry<Category, Double> entry : categoryTotals.entrySet()) {
            double percentage = (entry.getValue() / totalExpenses) * 100;
            percentages.put(entry.getKey(), percentage);
        }
        
        return percentages;
    }
    
    // Get percentage for top category
    public double getTopCategoryPercentage() {
        if (topCategory == null || totalExpenses == 0) {
            return 0;
        }
        
        return (categoryTotals.get(topCategory) / totalExpenses) * 100;
    }
    
    // Getters
    public double getTotalExpenses() {
        return totalExpenses;
    }
    
    public double getAverageExpense() {
        return averageExpense;
    }
    
    public double getHighestExpense() {
        return highestExpense == Double.MIN_VALUE ? 0 : highestExpense;
    }
    
    public double getLowestExpense() {
        return lowestExpense == Double.MAX_VALUE ? 0 : lowestExpense;
    }
    
    public Category getTopCategory() {
        return topCategory;
    }
    
    public Map<Category, Double> getCategoryTotals() {
        return new HashMap<>(categoryTotals);
    }
}