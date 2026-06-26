import java.util.ArrayList;
import java.util.HashMap;

public class Portfolio {

    private double balance;
    private HashMap<String, Integer> holdings;
    private ArrayList<Transaction> transactions;

    // Constructor
    public Portfolio() {
        balance = 100000; // Starting balance
        holdings = new HashMap<>();
        transactions = new ArrayList<>();
    }

    // Buy Stock
    public void buyStock(Stock stock, int quantity) {

        double total = stock.getPrice() * quantity;

        if (total > balance) {
            System.out.println("Insufficient Balance!");
            return;
        }

        balance -= total;

        holdings.put(stock.getSymbol(),
                holdings.getOrDefault(stock.getSymbol(), 0) + quantity);

        transactions.add(new Transaction(
                "BUY",
                stock.getSymbol(),
                quantity,
                total));

        System.out.println("Stock purchased successfully!");
    }

    // Sell Stock
    public void sellStock(Stock stock, int quantity) {

        if (!holdings.containsKey(stock.getSymbol())) {
            System.out.println("You don't own this stock.");
            return;
        }

        int owned = holdings.get(stock.getSymbol());

        if (quantity > owned) {
            System.out.println("Not enough shares to sell.");
            return;
        }

        double total = stock.getPrice() * quantity;

        balance += total;

        if (quantity == owned) {
            holdings.remove(stock.getSymbol());
        } else {
            holdings.put(stock.getSymbol(), owned - quantity);
        }

        transactions.add(new Transaction(
                "SELL",
                stock.getSymbol(),
                quantity,
                total));

        System.out.println("Stock sold successfully!");
    }

    // Display Portfolio
    public void showPortfolio() {

        System.out.println("\n===== YOUR PORTFOLIO =====");

        System.out.println("Available Balance : ₹" + balance);

        if (holdings.isEmpty()) {
            System.out.println("No stocks purchased.");
        } else {
            System.out.println("\nYour Stocks:");

            for (String stock : holdings.keySet()) {
                System.out.println(stock + " : " + holdings.get(stock) + " shares");
            }
        }
    }

    // Display Transactions
    public void showTransactions() {

        System.out.println("\n===== TRANSACTION HISTORY =====");

        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        for (Transaction t : transactions) {
            t.display();
        }
    }
}