package src;
public class Transaction {
    private final String objectName;
    private final double amount;
    private final int date;
    private final int count;
    private final String type;

    /*
     * Constructs a new Transaction object with the specified details.
     * @param objectName The name of the transaction object.
     * @param amount The amount of the transaction.
     * @param date The date of the transaction.
     * @param count The count of the transaction.
     * @param type The type of the transaction.
     */
    public Transaction(String objectName, double amount, int date, int count, String type) {
        this.objectName = objectName;
        this.amount = amount;
        this.date = date;
        this.count = count;
        this.type = type;
    }

    /*
     * Returns the name of the transaction object.
     * @return The object name.
     */
    public String getObjectName() {
        return objectName;
    }
    /*
     * Returns the amount of the transaction.
     * @return The amount.
     */
    public double getAmount() {
        return amount;
    }

    /*
     * Returns the date of the transaction.
     * @return The date.
     */
    public int getDate() {
        return date;
    }
    
    /*
     * Returns the count of the transaction.
     * @return The count.
     */
    public int getCount() {
        return count;
    }

    /*
     * Returns the type of the transaction.
     * @return The type.
     */

    public String getType() {
        return type;
    }
}
