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

    public Budget(double budget, String month) {
        this.totalExpenses = 0;
        this.budget = budget + rolloverBudget;
        rolloverBudget = 0.0;
        this.remainingBudget = this.budget;
        this.expenses = new ArrayList<>();
        this.month = month;
        this.transactions = new ArrayList<>();
    }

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

    public double getTotalExpenses() {
        return totalExpenses;
    }
    
    public double getRemainingBudget() {
        return remainingBudget;
    }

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
    
    public void printBudgetSummary() {
        IO.println("Total Expenses: " + this.totalExpenses);
        IO.println("Remaining Budget: " + this.remainingBudget);
    }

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

    public static double getYearExpenses() {
        return yearExpenses;
    }

}