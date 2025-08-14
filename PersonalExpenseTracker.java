import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

class Expense {
    private double amount;
    private String category;
    private String description;
    private String date;

    public Expense(double amount, String category, String description) {
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return date + " | " + category + " | " + amount + " | " + description;
    }
}

class ExpenseTracker {
    private final String FILE_NAME = "expenses.txt";

    public ExpenseTracker() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (IOException e) {
            System.out.println("Error initializing file: " + e.getMessage());
        }
    }

    public void addExpense(double amount, String category, String description) {
        Expense expense = new Expense(amount, category, description);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(expense.toString());
            writer.newLine();
            System.out.println("\n✅ Expense added successfully!\n");
        } catch (IOException e) {
            System.out.println("Error saving expense: " + e.getMessage());
        }
    }

    public void viewExpenses() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            boolean hasData = false;
            System.out.println("\n📜 All Expenses:\n");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                hasData = true;
            }
            if (!hasData) {
                System.out.println("📂 No expenses recorded yet.");
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("Error reading expenses: " + e.getMessage());
        }
    }

    public void totalSpending() {
        double total = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    String[] parts = line.split("\\|");
                    total += Double.parseDouble(parts[2].trim());
                } catch (Exception ignore) {}
            }
            System.out.printf("\n💰 Total Spending: ₹%.2f\n\n", total);
        } catch (IOException e) {
            System.out.println("Error calculating total: " + e.getMessage());
        }
    }
}

public class PersonalExpenseTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExpenseTracker tracker = new ExpenseTracker();

        while (true) {
            System.out.println("==== Personal Expense Tracker ====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. View Total Spending");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    try {
                        System.out.print("Enter amount: ₹");
                        double amount = Double.parseDouble(sc.nextLine());
                        System.out.println("Categories: Food, Travel, Shopping, Other");
                        System.out.print("Enter category: ");
                        String category = sc.nextLine();
                        System.out.print("Enter description: ");
                        String description = sc.nextLine();
                        tracker.addExpense(amount, category, description);
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Invalid amount. Please enter a number.\n");
                    }
                    break;
                case "2":
                    tracker.viewExpenses();
                    break;
                case "3":
                    tracker.totalSpending();
                    break;
                case "4":
                    System.out.println("👋 Exiting. Have a great day!");
                    sc.close();
                    return;
                default:
                    System.out.println("❌ Invalid choice. Please try again.\n");
            }
        }
    }
}
