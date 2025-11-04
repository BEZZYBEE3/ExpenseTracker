import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class ExpenseManager {
    private List<Expense> expenses = new ArrayList<>();
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public void addExpense(Expense expense) {
        expenses.add(expense);
    }

    public void viewAll() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }
        System.out.println("\nDate         | Category     | Description               | Amount");
        System.out.println("--------------------------------------------------------------------");
        for (Expense e : expenses) {
            System.out.println(e);
        }
    }

    public void filterByCategory(String category) {
        boolean found = false;
        for (Expense e : expenses) {
            if (e.getCategory().equalsIgnoreCase(category)) {
                if (!found) {
                    System.out.println("\nExpenses in category: " + category);
                    System.out.println("--------------------------------------------------------------");
                }
                System.out.println(e);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No expenses found in this category.");
        }
    }

    public void monthlySummary(int month, int year) {
        double total = 0;
        for (Expense e : expenses) {
            if (e.getDate().getMonthValue() == month && e.getDate().getYear() == year) {
                total += e.getAmount();
            }
        }
        System.out.printf("Total expenses for %d-%02d: ₦%.2f\n", year, month, total);
    }

    public void saveToFile(String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Expense e : expenses) {
                writer.write(String.format("%s,%s,%s,%.2f%n",
                        e.getDate(), e.getCategory(), e.getDescription(), e.getAmount()));
            }
            System.out.println("Expenses saved successfully to file.");
        } catch (IOException ex) {
            System.out.println("Error saving file: " + ex.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        File file = new File(filename);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 4);
                if (parts.length == 4) {
                    LocalDate date = LocalDate.parse(parts[0], FORMATTER);
                    String category = parts[1];
                    String description = parts[2];
                    double amount = Double.parseDouble(parts[3]);
                    expenses.add(new Expense(date, category, description, amount));
                }
            }
            System.out.println("Expenses loaded successfully.");
        } catch (IOException ex) {
            System.out.println("Error loading file: " + ex.getMessage());
        }
    }
}
