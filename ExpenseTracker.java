import java.util.Scanner;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

class BudgetExceededException extends Exception {
    public BudgetExceededException(String msg) {
        super(msg);
    }
}

class Expense {
    String day;
    String category;
    double amount;

    Expense(String day, String category, double amount) {
        this.day = day;
        this.category = category;
        this.amount = amount;
    }

    public String toString() {
        return day + " " + category + " " + amount;
    }
}

public class WeeklyExpenses {

    static Expense[] expenses = new Expense[50];
    static int count = 0;
    static double weeklyBudget = 3000;

    static Scanner sc = new Scanner(System.in);
    static String fileName = "WeeklyExpenseReport.txt";

    public static void main(String[] args) {

        int choice;
        do {
            System.out.println("\n===== WEEKLY EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. Weekly Summary");
            System.out.println("3. Category-wise Analysis");
            System.out.println("4. Budget Monitoring");
            System.out.println("5. Expense Report Generation");
            System.out.println("6. Save Report to File");
            System.out.println("7. Read Report from File");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: addExpense(); break;
                case 2: weeklySummary(); break;
                case 3: categoryAnalysis(); break;
                case 4: budgetMonitoring(); break;
                case 5: expenseReport(); break;
                case 6: saveReportToFile(); break;
                case 7: readReportFromFile(); break;
                case 8: System.out.println("Thank you! Exiting..."); break;
                default: System.out.println("Invalid Choice!");
            }

        } while (choice != 8);
    }

    static void addExpense() {
        try {
            if (count >= expenses.length) {
                System.out.println("Expense limit reached!");
                return;
            }

            double total = getTotalExpense();
            if (total >= weeklyBudget)
                throw new BudgetExceededException("Budget already exceeded!");

            System.out.print("Enter Day: ");
            String day = sc.nextLine();

            System.out.print("Enter Category (Food/Travel/Other): ");
            String category = sc.nextLine();

            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();
            sc.nextLine();

            if (amount <= 0) {
                System.out.println("Amount must be positive!");
                return;
            }

            if (total + amount > weeklyBudget)
                throw new BudgetExceededException("Weekly budget exceeded!");

            expenses[count++] = new Expense(day, category, amount);
            System.out.println("Expense Added Successfully!");

        } catch (BudgetExceededException e) {
            System.out.println("Warning: " + e.getMessage());
        }
    }

    static void weeklySummary() {
        System.out.println("\n--- Weekly Summary ---");
        if (count == 0) {
            System.out.println("No expenses recorded.");
            return;
        }

        for (int i = 0; i < count; i++)
            System.out.println(expenses[i]);

        System.out.println("Total Expense: " + getTotalExpense());
    }

    static void categoryAnalysis() {
        double food = 0, travel = 0, other = 0;

        for (int i = 0; i < count; i++) {
            String cat = expenses[i].category.toLowerCase();
            if (cat.equals("food"))
                food += expenses[i].amount;
            else if (cat.equals("travel")) 
                travel += expenses[i].amount;
            else
                other += expenses[i].amount;
        }

        System.out.println("\n--- Category-wise Analysis ---");
        System.out.println("Food   : " + food);
        System.out.println("Travel : " + travel);
        System.out.println("Other  : " + other);
    }

    static void budgetMonitoring() {
        double total = getTotalExpense();

        System.out.println("\n--- Budget Monitoring ---");
        System.out.println("Weekly Budget : " + weeklyBudget);
        System.out.println("Total Spent   : " + total);
        System.out.println("Remaining     : " + (weeklyBudget - total));

        if (total > weeklyBudget)
            System.out.println("ALERT: Budget Exceeded!");
        else if (total >= weeklyBudget * 0.8)
            System.out.println("Warning: 80% of budget used!");
        else
            System.out.println("Budget is under control");
    }

    static void expenseReport() {
        if (count == 0) {
            System.out.println("No expenses to generate report.");
            return;
        }

        System.out.println("\n===== WEEKLY EXPENSE REPORT =====");
        for (int i = 0; i < count; i++)
            System.out.println(expenses[i]);

        System.out.println("Total Weekly Expense: " + getTotalExpense());
    }
    
    static void saveReportToFile() {
        try (FileWriter fw = new FileWriter("C:\\sample\\write.txt")) {

            fw.write("===== WEEKLY EXPENSE REPORT =====\n");
            for (int i = 0; i < count; i++)
                fw.write(expenses[i] + "\n");

            fw.write("\nTotal Expense: " + getTotalExpense());

            System.out.println("Report saved to file successfully!");

        } catch (IOException e) {
            System.out.println("File Write Error: " + e.getMessage());
        }
    }

    static void readReportFromFile() {
        try (FileReader fr = new FileReader("C:\\sample\\write.txt")) {

            int ch;
            System.out.println("\n--- Reading Report from File ---");
            while ((ch = fr.read()) != -1)
                System.out.print((char) ch);

        } catch (IOException e) {
            System.out.println("File Read Error: " + e.getMessage());
        }
    }

    static double getTotalExpense() {
        double total = 0;
        for (int i = 0; i < count; i++)
            total += expenses[i].amount;
        return total;
    }
}

