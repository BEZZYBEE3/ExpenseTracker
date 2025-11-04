import java.time.LocalDate;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            ExpenseManager manager = new ExpenseManager();
            String filename = "expenses.csv";

            manager.loadFromFile(filename);

            while (true) {
                System.out.println("\n===== EXPENSE TRACKER =====");
                System.out.println("1. Add Expense");
                System.out.println("2. View All Expenses");
                System.out.println("3. Filter by Category");
                System.out.println("4. Monthly Summary");
                System.out.println("5. Save & Exit");
                System.out.print("Choose an option: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter date (YYYY-MM-DD): ");
                        LocalDate date = LocalDate.parse(sc.nextLine());
                        System.out.print("Enter category: ");
                        String category = sc.nextLine();
                        System.out.print("Enter description: ");
                        String desc = sc.nextLine();
                        System.out.print("Enter amount: ");
                        double amount = sc.nextDouble();
                        manager.addExpense(new Expense(date, category, desc, amount));
                        System.out.println("Expense added successfully!");
                        break;
                    case 2:
                        manager.viewAll();
                        break;
                    case 3:
                        System.out.print("Enter category to filter: ");
                        String cat = sc.nextLine();
                        manager.filterByCategory(cat);
                        break;
                    case 4:
                        System.out.print("Enter year: ");
                        int year = sc.nextInt();
                        System.out.print("Enter month (1-12): ");
                        int month = sc.nextInt();
                        manager.monthlySummary(month, year);
                        break;
                    case 5:
                        manager.saveToFile(filename);
                        System.out.println("Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid choice, try again.");
                }
            }
        }
    }
}
