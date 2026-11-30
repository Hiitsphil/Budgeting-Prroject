package src;
public class Main{
    public static void main(String[] args) {
        Budget exampleBudget = new Budget(1000.0, "January");
        Transaction airpods2 = new Transaction("Airpods 2", 200.0, 1, 1, "purchase");
        exampleBudget.addPurchase(airpods2);
        Transaction iPad = new Transaction("iPad", 500.0, 2, 1, "purchase");
        exampleBudget.addPurchase(iPad);
        exampleBudget.endMonth();
    }
}
