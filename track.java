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
}

