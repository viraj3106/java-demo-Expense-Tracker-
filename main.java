import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        track tr = new track();

        System.out.println("EXPENSE TRACKER");
        System.out.println("================");

        while (true) {
            showMenu();
            System.out.print("Enter choice: ");
            int ch;
            try {
                ch = Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Invalid input.\n");
                continue;
            }

            switch (ch) {
                case 1:
                    addExpense(sc, tr);
                    break;
                case 2:
                    tr.viewAllExpenses();
                    break;
                case 3:
                    viewByCat(sc, tr);
                    break;
                case 4:
                    System.out.println("Total: $" + tr.calculateTotal());
                    System.out.println("Transactions: " + tr.getExpenseCount());
                    break;
                case 5:
                    deleteExpense(sc, tr);
                    break;
                case 6:
                    tr.printSummaryStatistics();
                    break;
                case 7:
                    searchExpenses(sc, tr);
                    break;
                case 8:
                    exportExpenses(sc, tr);
                    break;
                case 9:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Use 1-9.\n");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n+--------------------+");
        System.out.println("|      MENU          |");
        System.out.println("+--------------------+");
        System.out.println("| 1. Add Expense     |");
        System.out.println("| 2. View All        |");
        System.out.println("| 3. By Category     |");
        System.out.println("| 4. Total           |");
        System.out.println("| 5. Delete          |");
        System.out.println("| 6. Summary Stats   |");
        System.out.println("| 7. Search Keyword  |");
        System.out.println("| 8. Export to File  |");
        System.out.println("| 9. Exit            |");
        System.out.println("+--------------------+");
    }




    private static void addExpense(Scanner sc, track tr) {
        System.out.print("Description: ");
        String desc = sc.nextLine().trim();
        if (desc.isEmpty()) {
            System.out.println("Description required.");
            return;
        }

        System.out.print("Amount: ");
        double amt;
        try {
            amt = Double.parseDouble(sc.nextLine().trim());
            if (amt <= 0) {
                System.out.println("Amount must be positive.");
                return;
            }
        } catch (Exception e) {
            System.out.println("Invalid amount.");
            return;
        }

        System.out.print("Date (YYYY-MM-DD) [Leave empty for today]: ");
        String date = sc.nextLine().trim();
        if (date.isEmpty()) {
            date = java.time.LocalDate.now().toString();
        } else {
            try {
                java.time.LocalDate.parse(date);
            } catch (java.time.format.DateTimeParseException ex) {
                System.out.println("Invalid date format. Use YYYY-MM-DD.");
                return;
            }
        }

        System.out.print("Category: ");
        String cat = sc.nextLine().trim();
        if (cat.isEmpty()) {
            cat = "Other";
        }

        expense e = new expense(desc, amt, date, cat);
        tr.addExpense(e);
    }

    private static void viewByCat(Scanner sc, track tr) {
        System.out.print("Enter category: ");
        String cat = sc.nextLine().trim();
        if (cat.isEmpty()) {
            System.out.println("Category required.");
            return;
        }
        tr.viewExpensesByCategory(cat);
    }

    private static void deleteExpense(Scanner sc, track tr) {
        tr.viewAllExpenses();
        if (tr.getExpenseCount() == 0) return;

        System.out.print("Enter number to delete: ");
        int idx;
        try {
            idx = Integer.parseInt(sc.nextLine().trim()) - 1;
        } catch (Exception e) {
            System.out.println("Invalid number.");
            return;
        }
        tr.deleteExpense(idx);
    }

    private static void searchExpenses(Scanner sc, track tr) {
        System.out.print("Enter keyword to search: ");
        String keyword = sc.nextLine().trim();
        if (keyword.isEmpty()) {
            System.out.println("Keyword required.");
            return;
        }
        tr.searchExpensesByDescription(keyword);
    }

    private static void exportExpenses(Scanner sc, track tr) {
        System.out.print("Enter filename to export to (e.g. expenses.txt): ");
        String filename = sc.nextLine().trim();
        if (filename.isEmpty()) {
            System.out.println("Filename required.");
            return;
        }
        tr.exportToFile(filename);
    }
}



