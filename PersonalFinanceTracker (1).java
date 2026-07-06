import java.util.Scanner;

/**
 * PersonalFinanceTracker.java
 *
 * A basic personal finance tracker that manages a user's monthly income,
 * expenses, and savings goal. Demonstrates use of String, double, int,
 * and boolean data types along with arithmetic operations and formatted
 * output.
 */
public class PersonalFinanceTracker {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // ---------- Variable Declaration and Initialization ----------
        String Name;              // User's name
        double MonthlyIncome;     // Total income per month
        double RentExpense;       // Monthly rent cost
        double GroceryExpense;    // Monthly grocery cost
        double SavingGoal;        // Desired savings amount
        boolean IsGoalMet;        // Whether savings goal was achieved
        double TotalExpenses;     // Sum of all expenses
        double Savings;           // Income remaining after expenses
        int monthNumber;          // Example int variable: which month is being tracked

        // ---------- Collect User Input ----------
        System.out.println("=== Personal Finance Tracker ===");

        System.out.print("Enter your name: ");
        Name = input.nextLine();

        System.out.print("Enter the month number (1-12): ");
        monthNumber = input.nextInt();

        System.out.print("Enter your monthly income: ");
        MonthlyIncome = input.nextDouble();

        System.out.print("Enter your rent expense: ");
        RentExpense = input.nextDouble();

        System.out.print("Enter your grocery expense: ");
        GroceryExpense = input.nextDouble();

        System.out.print("Enter your savings goal: ");
        SavingGoal = input.nextDouble();

        // ---------- Basic Input Validation (Edge Case Handling) ----------
        if (MonthlyIncome < 0) {
            MonthlyIncome = 0;
        }
        if (RentExpense < 0) {
            RentExpense = 0;
        }
        if (GroceryExpense < 0) {
            GroceryExpense = 0;
        }
        if (SavingGoal < 0) {
            SavingGoal = 0;
        }

        // ---------- Printing User Information ----------
        System.out.println();
        System.out.println("Welcome, " + Name + "! Let's review month #" + monthNumber + " finances.");
        System.out.printf("Monthly Income:   $%.2f%n", MonthlyIncome);
        System.out.printf("Rent Expense:     $%.2f%n", RentExpense);
        System.out.printf("Grocery Expense:  $%.2f%n", GroceryExpense);

        // ---------- Calculation of Total Expenses ----------
        TotalExpenses = RentExpense + GroceryExpense;
        System.out.printf("Total Expenses:   $%.2f%n", TotalExpenses);

        // ---------- Calculation and Evaluation of Savings ----------
        Savings = MonthlyIncome - TotalExpenses;

        // Compare Savings to the SavingGoal to determine if the goal was met
        IsGoalMet = Savings >= SavingGoal;

        System.out.printf("Savings:          $%.2f%n", Savings);
        System.out.println("Savings Goal Met: " + (IsGoalMet ? "Yes" : "No"));

        // ---------- Summary and Output ----------
        System.out.println();
        System.out.println("=== Monthly Summary ===");
        System.out.println("Name:            " + Name);
        System.out.printf("Income:          $%.2f%n", MonthlyIncome);
        System.out.printf("Total Expenses:  $%.2f%n", TotalExpenses);
        System.out.printf("Savings:         $%.2f%n", Savings);
        System.out.printf("Savings Goal:    $%.2f%n", SavingGoal);
        System.out.println("Goal Achieved:   " + (IsGoalMet ? "Yes" : "No"));

        if (IsGoalMet) {
            System.out.println("Great job, " + Name + "! You met your savings goal this month.");
        } else {
            System.out.println("Keep going, " + Name + "! You didn't quite reach your savings goal.");
        }

        input.close();
    }
}
