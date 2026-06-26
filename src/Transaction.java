public class Transaction {

    private String type;
    private String stockName;
    private int quantity;
    private double totalPrice;

    // Constructor
    public Transaction(String type, String stockName, int quantity, double totalPrice) {
        this.type = type;
        this.stockName = stockName;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
    }

    // Display transaction details
    public void display() {
        System.out.println("Transaction Type : " + type);
        System.out.println("Stock            : " + stockName);
        System.out.println("Quantity         : " + quantity);
        System.out.println("Total Price      : ₹" + totalPrice);
        System.out.println("-------------------------------");
    }
}