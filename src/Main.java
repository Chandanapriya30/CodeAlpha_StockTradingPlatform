import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StockMarket market = new StockMarket();
        Portfolio portfolio = new Portfolio();

        int choice;

        do {
            System.out.println("\n======================================");
            System.out.println("     STOCK TRADING PLATFORM");
            System.out.println("======================================");
            System.out.println("1. Display Available Stocks");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Transaction History");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    market.displayStocks();
                    break;

                case 2:
                    market.displayStocks();

                    System.out.print("\nEnter Stock Symbol: ");
                    String buySymbol = sc.next();

                    Stock buyStock = market.findStock(buySymbol);

                    if (buyStock == null) {
                        System.out.println("Invalid Stock Symbol!");
                        break;
                    }

                    System.out.print("Enter Quantity: ");
                    int buyQty = sc.nextInt();

                    portfolio.buyStock(buyStock, buyQty);
                    break;

                case 3:
                    portfolio.showPortfolio();

                    System.out.print("\nEnter Stock Symbol: ");
                    String sellSymbol = sc.next();

                    Stock sellStock = market.findStock(sellSymbol);

                    if (sellStock == null) {
                        System.out.println("Invalid Stock Symbol!");
                        break;
                    }

                    System.out.print("Enter Quantity: ");
                    int sellQty = sc.nextInt();

                    portfolio.sellStock(sellStock, sellQty);
                    break;

                case 4:
                    portfolio.showPortfolio();
                    break;

                case 5:
                    portfolio.showTransactions();
                    break;

                case 6:
                    System.out.println("\nThank you for using Stock Trading Platform!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
