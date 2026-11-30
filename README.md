# Budgetting Project For College Students

A budgeting file that helps you track spending.

![Demo_Video](https://youtu.be/DIOF8tF2Hg0)
### If the above link doesn't work
- Demo video: https://youtu.be/DIOF8tF2Hg0

## The Problem

I want to track my income and spending so I can manage my finances better. 
Help me set aside gas money (as a commuter) and to also allocate some funds for fun.
## How It Works

### First you want to create a Transaction object using this template:

 - Transaction(objectName,  amount,  date,  count,  type)
 - Where:
    - objectName is a String ("exampleName"), for the sake of bugs, do not use characters other than numbers and letters.
    - amount is a double (xx.xx)
    - date is an integer of the day of the month, ex: Nov 29, then date would be 29
    - count is an integer of how many of this particular object was purchased
    - type, also a String. This is whether this is a PURCHASE or a REFUND

Then you can create a budget using this template:
- Budget(budget, month)
  - budget is a double value
  - Month is a string
- Budget has several methods including:
  - addPurchase(purchase)
  - addRefund(refund)
  - endMonth()
  - getTotalExpenses()
  - getRemainingBudget()
  - getTransaction(name)
  - getTransaction(date)
  - printBudgetSummary()
  - createSummaryFile()
  - getYearExpenses()

---

### Method Explanations, Steps to Use, and Limitations

#### 1. Budget(double budget, String month) (Constructor)
- Explanation: Initializes a Budget instance for a specific month, adding any rolloverBudget carried over from a previous month's endMonth() call and resetting rolloverBudget to 0.0.
- Steps to Use:
  - Call new Budget(amount, "MonthName") (for example, `new Budget(1000.0, "Jan")`).
  - Call `endMonth()` on any earlier Budget first if you want its remaining balance to roll into this one.
- Limitations:
  - Relies on static rolloverBudget, so budgets must be created in chronological order after calling endMonth() on the prior month.
  - Negative remaining balances from a previous month also roll over and reduce the starting budget of the new instance.

#### 2. addPurchase(Transaction purchase)
- Explanation: Validates and records a purchase, prompting the user (Y/N) for confirmation, updating expenses, totalExpenses, and remainingBudget, and storing the Transaction.
- Steps to Use:
  - Ensure `endMonth()` has not already been called on this Budget instance.
  - Create a Transaction with a positive amount and positive count.
  - Call budget.addPurchase(purchase) and enter Y (or N to cancel) when prompted.
- Limitations:
  - Blocks execution on an interactive terminal prompt (IO.readln(...)), which makes automated/non-interactive testing harder.
  - Rejects zero or negative amount and count, and catches broad Exceptions without retrying if an exception occurs inside the try block.

#### 3. addRefund(Transaction refund)
- Explanation: Validates and records a refund after Y/N confirmation, appending -refundAmount to expenses, subtracting from totalExpenses, adding to remainingBudget, and saving the Transaction.
- Steps to Use:
  - Ensure endMonth() has not already been called on this Budget instance.
  - Create a Transaction with a positive amount and positive count.
  - Call budget.addRefund(refund) and confirm with Y (or N to cancel).
- Limitations:
  - Also blocks on interactive terminal input (IO.readln(...)).
  - Stores the original refund object in transactions without negating its amount or changing its type, so exported CSV rows may still show positive numbers for refunds.

#### 4. endMonth()
- Explanation: Closes out the month by generating `BudgetSummary_<month>.csv`, saving remainingBudget into rolloverBudget for the next month, adding totalExpenses to yearExpenses, printing a summary, and marking the month as closed.
- Steps to Use:
  - Finish adding all purchases and refunds for the current month.
  - Call budget.endMonth() once before creating the next month's Budget.
- Limitations:
  - Can only be called once per Budget instance (hasCalledEndMonth blocks repeat calls).
  - Updates rolloverBudget and yearExpenses even if createSummaryFile() encounters an IOException.

#### 5. getTotalExpenses()
- Explanation: Returns the current month's totalExpenses as a double (purchases increase it; refunds decrease it).
- Steps to Use:
  - Call `double total = budget.getTotalExpenses();` after creating the budget or adding transactions.
- Limitations:
  - Reflects only that specific Budget instance's monthly expenses, not the cumulative yearly total (getYearExpenses()).

#### 6. getRemainingBudget()
- Explanation: Returns the current month's remainingBudget as a double (starting from budget + rolloverBudget, minus purchases, plus refunds).
- Steps to Use:
  - Call `double remaining = budget.getRemainingBudget();` whenever you need the current balance.
- Limitations:
  - Can become negative if expenses exceed the available budget plus rollover.

#### 7. getTransaction(String name)
- Explanation: Searches transactions for entries whose objectName matches name (case-insensitive) and prints matching details or a "not found" message.
- Steps to Use:
  - Call `budget.getTransaction("Item Name")` with the target object name.
- Limitations:
  - Prints directly to IO.println(...) and returns void.
  - Matches exact names (case-insensitively) rather than partial keywords.

#### 8. getTransaction(int date)
- Explanation: Searches transactions for entries matching the given integer date and prints matching details or a "not found" message.
- Steps to Use:
  - Call `budget.getTransaction(29)` (using the same integer date format stored in your Transaction objects).
- Limitations:
  - Prints directly and returns void instead of returning matching transactions.
  - Relies on callers using a consistent integer date convention (such as YYYYMMDD or day-of-month).

#### 9. printBudgetSummary()
- Explanation: Prints the current totalExpenses and remainingBudget for the month.
- Steps to Use:
  - Call `budget.printBudgetSummary()` at any point during the month to check current totals.
- Limitations:
  - Only prints totalExpenses and remainingBudget (does not print the starting budget or transaction list).

#### 10. createSummaryFile()
- Explanation: Writes `BudgetSummary_<month>.csv` in the working directory, including an over-budget warning if totalExpenses > budget and a CSV table of transactions.
- Steps to Use:
  - Call   `budget.createSummaryFile()` directly if you want a CSV snapshot mid-month (it is also called automatically inside `endMonth()`).
- Limitations:
  - Overwrites any existing `BudgetSummary_<month>.csv` for that same month label.
  - Does not quote fields containing commas (such as commas inside objectName) and prints amount * count as-is rather than negating refunds.

#### 11. getYearExpenses()
- Explanation: Returns the static yearExpenses total accumulated across months when `endMonth()` is called.
- Steps to Use:
  - Call `Budget.getYearExpenses()` after calling `endMonth()` on one or more monthly Budget instances.
- Limitations:
  - Only increases when `endMonth()` is called—unclosed months are not included yet.
  - Because it is static with no reset method, it accumulates across the entire JVM run until the program exits.




![Eisenhower diagram](src/eisenhowerMatrix.jpg)
![System Diagram](systemDiagram.drawio.png)

## Tech Stack

- **Language:** Java
- **Libraries:** 
    - java.io.FileWriter
    - java.io.IOException
    - java.io.PrintWriter
    - java.util.ArrayList


## Setup

```bash
git clone https://github.com/Hiitsphil/Budgeting-Prroject
cd Budgeting-Prroject
mkdir -p out
javac -d out src/*.java
java -cp out src.Main
```

## Roadmap

- [ ] Desktop notifications
- [ ] Option to choose file format for export (JSON, .txt, .csv)
- [ ] Refund values will display as negative in file formats
- [ ] Expand beyond just printing to the terminal, use return more
- [ ] Create a GUI to make it more user friendly.
- [ ] Make it so files don't have to be created for users to review history
- [ ] Add option to toggle Rollover Budget effects
- [ ] Add ability to maintain memory

## Author

Philemon Adeogun | https://github.com/Hiitsphil/Budgeting-Prroject
