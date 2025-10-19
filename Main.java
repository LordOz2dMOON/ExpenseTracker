// Main.java
import java.util.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static ExpenseTracker tracker = new ExpenseTracker();
    
    public static void main(String[] args) {
        System.out.println("=== Personal Expense Tracker ===\n");
        
        // Load existing expenses from file
        tracker.loadFromFile();
        
        boolean running = true;
        
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addExpense();
                    break;
                case 2:
                    viewAllExpenses();
                    break;
                case 3:
                    viewExpensesByCategory();
                    break;
                case 4:
                    viewMonthlyReport();
                    break;
                case 5:
                    viewInsights();
                    break;
                case 6:
                    deleteExpense();
                    break;
                case 7:
                    tracker.saveToFile();
                    System.out.println("Expenses saved. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.\n");
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("1. Add Expense");
        System.out.println("2. View All Expenses");
        System.out.println("3. View Expenses by Category");
        System.out.println("4. View Monthly Report");
        System.out.println("5. View Spending Insights");
        System.out.println("6. Delete Expense");
        System.out.println("7. Save and Exit");
        System.out.println();
    }
    
    private static void addExpense() {
        System.out.println("\n--- Add New Expense ---");
        
        String description = getStringInput("Description: ");
        double amount = getDoubleInput("Amount: $");
        
        System.out.println("\nCategories:");
        Category[] categories = Category.values();
        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i]);
        }
        
        int categoryChoice = getIntInput("Select category (1-" + categories.length + "): ");
        
        if (categoryChoice < 1 || categoryChoice > categories.length) {
            System.out.println("Invalid category. Using OTHERS.");
            categoryChoice = categories.length;
        }
        
        Category category = categories[categoryChoice - 1];
        String date = getStringInput("Date (YYYY-MM-DD) or press Enter for today: ");
        
        if (date.trim().isEmpty()) {
            date = java.time.LocalDate.now().toString();
        }
        
        Expense expense = new Expense(description, amount, category, date);
        tracker.addExpense(expense);
        
        System.out.println("\n✓ Expense added successfully!");
    }
    
    private static void viewAllExpenses() {
        System.out.println("\n--- All Expenses ---");
        List<Expense> expenses = tracker.getAllExpenses();
        
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }
        
        System.out.printf("%-5s %-15s %-12s %-15s %-10s%n", 
                         "ID", "Date", "Amount", "Category", "Description");
        System.out.println("─".repeat(70));
        
        for (Expense expense : expenses) {
            System.out.printf("%-5d %-15s $%-11.2f %-15s %-10s%n",
                             expense.getId(),
                             expense.getDate(),
                             expense.getAmount(),
                             expense.getCategory(),
                             expense.getDescription());
        }
        
        System.out.printf("%nTotal: $%.2f%n", tracker.getTotalExpenses());
    }
    
    private static void viewExpensesByCategory() {
        System.out.println("\n--- Expenses by Category ---");
        Map<Category, List<Expense>> byCategory = tracker.getExpensesByCategory();
        
        if (byCategory.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }
        
        for (Map.Entry<Category, List<Expense>> entry : byCategory.entrySet()) {
            Category category = entry.getKey();
            List<Expense> expenses = entry.getValue();
            double total = tracker.getTotalByCategory(category);
            
            System.out.printf("%n%s (Total: $%.2f)%n", category, total);
            System.out.println("─".repeat(50));
            
            for (Expense expense : expenses) {
                System.out.printf("  %s - $%.2f - %s%n",
                                 expense.getDate(),
                                 expense.getAmount(),
                                 expense.getDescription());
            }
        }
    }
    
    private static void viewMonthlyReport() {
        String month = getStringInput("\nEnter month (YYYY-MM): ");
        
        System.out.printf("%n--- Report for %s ---%n", month);
        List<Expense> monthlyExpenses = tracker.getExpensesByMonth(month);
        
        if (monthlyExpenses.isEmpty()) {
            System.out.println("No expenses for this month.");
            return;
        }
        
        double total = 0;
        Map<Category, Double> categoryTotals = new HashMap<>();
        
        for (Expense expense : monthlyExpenses) {
            total += expense.getAmount();
            Category cat = expense.getCategory();
            categoryTotals.put(cat, categoryTotals.getOrDefault(cat, 0.0) + expense.getAmount());
        }
        
        System.out.printf("%nTotal Expenses: $%.2f%n", total);
        System.out.println("\nBreakdown by Category:");
        
        for (Map.Entry<Category, Double> entry : categoryTotals.entrySet()) {
            double percentage = (entry.getValue() / total) * 100;
            System.out.printf("  %s: $%.2f (%.1f%%)%n",
                             entry.getKey(),
                             entry.getValue(),
                             percentage);
        }
    }
    
    private static void viewInsights() {
        System.out.println("\n--- Spending Insights ---");
        
        SpendingInsights insights = tracker.getSpendingInsights();
        
        System.out.printf("Total Expenses: $%.2f%n", insights.getTotalExpenses());
        System.out.printf("Average Expense: $%.2f%n", insights.getAverageExpense());
        System.out.printf("Highest Expense: $%.2f%n", insights.getHighestExpense());
        System.out.printf("Lowest Expense: $%.2f%n", insights.getLowestExpense());
        
        System.out.println("\nTop Spending Category: " + insights.getTopCategory());
        
        System.out.println("\nSpending Distribution:");
        Map<Category, Double> distribution = insights.getCategoryPercentages();
        for (Map.Entry<Category, Double> entry : distribution.entrySet()) {
            System.out.printf("  %s: %.1f%%%n", entry.getKey(), entry.getValue());
        }
        
        // Recommendations
        System.out.println("\n💡 Recommendations:");
        if (insights.getTopCategoryPercentage() > 40) {
            System.out.printf("  • Your %s spending is %.1f%% of total. Consider reviewing this category.%n",
                             insights.getTopCategory(),
                             insights.getTopCategoryPercentage());
        }
        
        if (insights.getAverageExpense() > 50) {
            System.out.println("  • Your average expense is high. Look for ways to reduce daily costs.");
        } else {
            System.out.println("  • You're maintaining good expense control!");
        }
    }
    
    private static void deleteExpense() {
        System.out.println("\n--- Delete Expense ---");
        int id = getIntInput("Enter expense ID to delete: ");
        
        if (tracker.deleteExpense(id)) {
            System.out.println("✓ Expense deleted successfully!");
        } else {
            System.out.println("✗ Expense not found.");
        }
    }
    
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
    
    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine());
                if (value < 0) {
                    System.out.println("Amount cannot be negative.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid amount.");
            }
        }
    }
}