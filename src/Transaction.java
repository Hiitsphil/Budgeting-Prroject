package src;
public class Transaction {
    private final String objectName;
    private final double amount;
    private final int date;
    private final int count;
    private final String type;

    public Transaction(String objectName, double amount, int date, int count, String type) {
        this.objectName = objectName;
        this.amount = amount;
        this.date = date;
        this.count = count;
        this.type = type;
    }
    
    public String getObjectName() {
        return objectName;
    }
    
    public double getAmount() {
        return amount;
    }

    public int getDate() {
        return date;
    }
    
    public int getCount() {
        return count;
    }

    public String getType() {
        return type;
    }
}
