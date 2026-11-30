package src;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;


public class Budget {
    private final double budget;
    private static double rolloverBudget = 0.0;
    private double totalExpenses;
    private static double yearExpenses = 0.0;
    private double remainingBudget;
    private ArrayList<Double> expenses;
    private ArrayList<Transaction> transactions;
    private final String month;
    private boolean hasCalledEndMonth = false;


    // Constructor for the Budget class uses parameters to initialize the budget and month, and sets up the
    // expenses and transactions lists. It also calculates the remaining budget based on the initial budget and any rollover from previous months.
    // @param budget The initial budget for the month.
    // @param month The name of the month for which the budget is being set.
    public Budget(double budget, String month) {
        this.totalExpenses = 0;
        this.budget = budget + rolloverBudget;
        rolloverBudget = 0.0;
        this.remainingBudget = this.budget;
        this.expenses = new ArrayList<>();
        this.month = month;
        this.transactions = new ArrayList<>();
    }

    /*
     * Prompts the user for confirmation before adding a purchase to the budget.
     * @return true if the user confirms, false otherwise.
     * This method is called before adding a purchase or refund to the budget to ensure that the user wants to proceed with the action. 
        * It reads the user's input and checks if it is 'Y' or 'N', returning true for 'Y' and false for 'N'. 
        * If the input is invalid, it prompts the user again 
        * until a valid response is received. Any exceptions during input reading are caught, and an error message 
        * is printed, prompting the user to try again.
     */
    private boolean confirmPrompt() {
        String userResponse = "";
        try{
            while(userResponse.isEmpty()){
                userResponse =  IO.readln("Are you sure you want to add this to your " + this.month + "'s budget? (Y/N): ").trim();
            }
            if(userResponse.equalsIgnoreCase("Y")) {
                return true;
            } else if(userResponse.equalsIgnoreCase("N")) {
                return false;
            } else {
                IO.println("Invalid input. Please enter 'Y' or 'N'.");
                return confirmPrompt();
            }
        }catch (Exception e){
            IO.println("Error: " + e.getMessage());
            IO.println("Please try the command again.");
            return confirmPrompt();
        }
    }

    /*
     * Ends the month and updates the rollover budget.
        * This method should be called at the end of each month to finalize the budget for that month.
        * It creates a summary file of the transactions and updates the rollover budget for the next month.
        * Checks if the method has already been called for the current month to prevent multiple calls.
        * If called multiple times, it will print an error message and return without making any changes.
     */
    
    public void endMonth() {
        if(hasCalledEndMonth) {
            IO.println("Error: 'endMonth()' has already been called for this month. Please create a new Budget instance for the next month.");
            return;
        }
        this.createSummaryFile();
        rolloverBudget = remainingBudget;
        yearExpenses += totalExpenses;
        IO.println("End of month summary:");
        IO.println("Total Expenses for the month: " + totalExpenses);
        IO.println("Remaining Budget for the month: " + remainingBudget);
        IO.println("Rollover Budget for next month: " + rolloverBudget);
        hasCalledEndMonth = true;
       
    }
    

    /*
     * Adds a purchase to the budget.
     * @param purchase The transaction representing the purchase to be added.
     * Checks if the 'endMonth()' method has been called for the current month. 
        * If it has, it will print an error message and return without adding the purchase.
     * Validates the purchase amount and count to ensure they are positive values. 
        * If not, it will print an error message and return without adding the purchase.
     * Prompts the user for confirmation before adding the purchase to the budget. If the user confirms, 
     * it updates the total expenses, remaining budget, and adds the transaction to the list of transactions. 
        * If the user cancels, it will print a cancellation message and return without adding the purchase.
     * Catches any exceptions that may occur during the process and prints an error message, 
        * prompting the user to try the command again.
     */
    public void addPurchase(Transaction purchase) {
        if(hasCalledEndMonth) {
            IO.println("Error: Cannot add purchases after 'endMonth()' has been called. Please create a new Budget instance for the next month.");
            return;
        }
        
        try{
            if (purchase.getAmount() <= 0 || purchase.getCount() <= 0) {
                IO.println("Error: Expense amount or count cannot be zero or negative.");
                return;
            }
            double cost = purchase.getAmount() * purchase.getCount();
            
            if (confirmPrompt()) {
                expenses.add(cost);
                totalExpenses += cost;
                remainingBudget -= cost;
                transactions.add(purchase);
                IO.println("Expense added: " + cost);
                IO.println("Total Expenses: " + totalExpenses);
                IO.println("remaining Budget: " + remainingBudget);
                IO.println("Please make sure to call the 'endMonth()' method at the end of the month to update the rollover budget.");
            } else {
                IO.println("Expense addition canceled.");
            }
        } catch (Exception e) {
            IO.println("Error: " + e.getMessage());
            IO.println("Please try the command again.");
        }
    }

    /*
     * Adds a refund to the budget.
     * @param refund The transaction representing the refund to be added.
     * Checks if the 'endMonth()' method has been called for the current month. 
        * If it has, it will print an error message and return without adding the refund.
     * Validates the refund amount and count to ensure they are positive values. 
        * If not, it will print an error message and return without adding the refund.
     * Prompts the user for confirmation before adding the refund to the budget. 
        * If the user confirms, it updates the total expenses, remaining budget, and adds the transaction 
        * to the list of transactions. If the user cancels, it will print a cancellation message and 
        * return without adding the refund.
     * Catches any exceptions that may occur during the process and prints an error message, 
        * prompting the user to try the command again.
     */
    public void addRefund(Transaction refund) {
        if(hasCalledEndMonth) {
            IO.println("Error: Cannot add refunds after 'endMonth()' has been called. Please create a new Budget instance for the next month.");
            return;
        }
        try{
            if (refund.getAmount() <= 0 || refund.getCount() <= 0) {
                IO.println("Error: Refund amount or count cannot be zero or negative.");
                return;
            }
            double refundAmount = refund.getAmount() * refund.getCount();
            if (confirmPrompt()) {
                expenses.add(-refundAmount);
                totalExpenses -= refundAmount;
                remainingBudget += refundAmount;
                transactions.add(refund);
                IO.println("Refund added: " + refundAmount);
                IO.println("Total Expenses: " + totalExpenses);
                IO.println("Remaining Budget: " + remainingBudget);
                IO.println("Please make sure to call the 'endMonth()' method at the end of the month to update the rollover budget.");
            } else {
                IO.println("Refund addition canceled.");
            }
        } catch (Exception e) {
            IO.println("Error: " + e.getMessage());
            IO.println("Please try the command again.");
        }
    }

    /*
     * Returns the total expenses for the current month.
     * @return The total expenses.
     */
    public double getTotalExpenses() {
        return totalExpenses;
    }

    /*
     * Returns the remaining budget for the current month.
     * @return The remaining budget.
     */
    public double getRemainingBudget() {
        return remainingBudget;
    }

    /*
     * Retrieves transactions by their name.
     * @param name The name of the transactions to retrieve.
     * If no transactions are found with the given name, it will print a message indicating that no transactions were found.
     * If transactions are found, it will print the details of each transaction, 
        * including the object name, amount, date, and count.
     */
    public void getTransaction(String name) {
        ArrayList<Transaction> tempTransactions = new ArrayList<>();
        for(Transaction transaction : transactions) {
            if(transaction.getObjectName().equalsIgnoreCase(name)) {
                tempTransactions.add(transaction);
            }
        }
        if (tempTransactions.isEmpty()) {
            IO.println("No transactions found with the given name.");
        } else {
            IO.println("Transactions found:");
            for (Transaction transaction : tempTransactions) {
                IO.println("- " + transaction.getObjectName() + ": $" + transaction.getAmount() + 
                " on " + transaction.getDate() + " (Count: " + transaction.getCount() + ")");
            }
        }
    }

    /*
     * Retrieves transactions by their date.
     * @param date The date of the transactions to retrieve.
     * If no transactions are found with the given date, it will print a message indicating that no transactions were found.
     * If transactions are found, it will print the details of each transaction, 
        * including the object name, amount, date, and count.
     */
    public void getTransaction(int date) {
        ArrayList<Transaction> tempTransactions = new ArrayList<>();
        for(Transaction transaction : transactions) {
            if(transaction.getDate() == date) {
                tempTransactions.add(transaction);
            }
        }
        if (tempTransactions.isEmpty()) {
            IO.println("No transactions found with the given date.");
        } else {
            IO.println("Transactions found:");
            for (Transaction transaction : tempTransactions) {
                IO.println("- " + transaction.getObjectName() + ": $" + transaction.getAmount() + 
                " on " + transaction.getDate() + " (Count: " + transaction.getCount() + ")");
            }
        }
    }
    
    /*
     * Prints a summary of the budget, including total expenses and remaining budget.
     */
    public void printBudgetSummary() {
        IO.println("Total Expenses: " + this.totalExpenses);
        IO.println("Remaining Budget: " + this.remainingBudget);
    }

    /*
     * Creates a summary file for the budget.
        * The summary file is named "BudgetSummary_<month>.csv" and contains a list of all transactions for the month, 
            * including their details.
        * If the total expenses exceed the budget, a warning message is included at the top of the file.
        * The file is created using a PrintWriter and FileWriter,
            *  and any IOExceptions that occur during the file writing process are caught and an error message is printed.
        * The summary file includes the following columns: Transactions, Total Cost, Date, Count, and Type.
     */
    public void createSummaryFile(){
        String fileType = "BudgetSummary_" + this.month + ".csv";
        try(PrintWriter writer  = new PrintWriter(new FileWriter(fileType))){
            if(totalExpenses > budget) {
                writer.println("Warning: Total expenses exceed the budget!");
            }
            writer.println("Transactions, Total Cost, Date, Count, Type");
            for(Transaction transaction : transactions) {
                writer.println(transaction.getObjectName() + ", " + (transaction.getAmount() * transaction.getCount()) + ", " + transaction.getDate() + ", " + transaction.getCount() + ", " + transaction.getType());
            }

        } catch (IOException e) {
            IO.println("Error writing to file: " + e.getMessage());
        }
    }
    
    /*
     * Returns the total expenses for the current year.
     * @return The total expenses.
     */
    public static double getYearExpenses() {
        return yearExpenses;
    }

}