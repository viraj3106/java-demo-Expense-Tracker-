import java.util.ArrayList;

public class track {
    private ArrayList<expense> expenses;

    public track() {
        expenses = new ArrayList<>();
    }

    public void addExpense(expense e) {
        expenses.add(e);
        System.out.println("Expense added successfully!");
    }

    public void viewAllExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }
        System.out.println("--- All Expenses ---");
        for (int i = 0; i < expenses.size(); i++) {
            System.out.println((i + 1) + ". " + expenses.get(i).toString());
        }
    }

    public void viewExpensesByCategory(String cat) {
        boolean found = false;
        System.out.println("Expenses in category: " + cat);
        for (int i = 0; i < expenses.size(); i++) {
            expense e = expenses.get(i);
            if (e.getCat().equalsIgnoreCase(cat)) {
                System.out.println((i + 1) + ". " + e.toString());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No expenses found for category: " + cat);
        }
    }

    public double calculateTotal() {
        double total = 0;
        for (expense e : expenses) {
            total += e.getAmt();
        }
        return total;
    }

    public void deleteExpense(int idx) {
        if (idx < 0 || idx >= expenses.size()) {
            System.out.println("Invalid expense number.");
            return;
        }
        expense removed = expenses.remove(idx);
        System.out.println("Deleted: " + removed.getDesc());
    }

    public int getExpenseCount() {
        return expenses.size();
    }

    public void printSummaryStatistics() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet to show summary statistics.");
            return;
        }
        double total = 0;
        double maxAmt = Double.NEGATIVE_INFINITY;
        expense maxExpense = null;
        for (expense e : expenses) {
            total += e.getAmt();
            if (e.getAmt() > maxAmt) {
                maxAmt = e.getAmt();
                maxExpense = e;
            }
        }
        double avg = total / expenses.size();
        System.out.println("--- Expense Summary Statistics ---");
        System.out.println("Total Expenses: $" + total);
        System.out.println("Average Expense: $" + String.format("%.2f", avg));
        if (maxExpense != null) {
            System.out.println("Highest Expense: " + maxExpense.getDesc() + " ($" + maxExpense.getAmt() + ")");
        }
    }

    public void searchExpensesByDescription(String keyword) {
        boolean found = false;
        System.out.println("Expenses matching: \"" + keyword + "\"");
        for (int i = 0; i < expenses.size(); i++) {
            expense e = expenses.get(i);
            if (e.getDesc().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println((i + 1) + ". " + e.toString());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No expenses matching \"" + keyword + "\" found.");
        }
    }

    public void exportToFile(String filename) {
        if (expenses.isEmpty()) {
            System.out.println("No expenses to export.");
            return;
        }
        try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(filename))) {
            writer.println("--- Expense Tracker Export ---");
            for (int i = 0; i < expenses.size(); i++) {
                writer.println((i + 1) + ". " + expenses.get(i).toString());
            }
            writer.println("Total Amount: $" + calculateTotal());
            System.out.println("Expenses exported successfully to " + filename);
        } catch (java.io.IOException e) {
            System.out.println("Error exporting expenses: " + e.getMessage());
        }
    }
}




