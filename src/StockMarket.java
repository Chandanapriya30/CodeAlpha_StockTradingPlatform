import java.util.ArrayList;

public class StockMarket {

    private ArrayList<Stock> stocks;

    // Constructor
    public StockMarket() {

        stocks = new ArrayList<>();

        stocks.add(new Stock("TCS", "Tata Consultancy Services", 3900));
        stocks.add(new Stock("INFY", "Infosys", 1500));
        stocks.add(new Stock("RELIANCE", "Reliance Industries", 2800));
        stocks.add(new Stock("WIPRO", "Wipro", 520));
        stocks.add(new Stock("HDFC", "HDFC Bank", 1700));
    }

    // Display all stocks
    public void displayStocks() {

        System.out.println("\n===== AVAILABLE STOCKS =====");

        for (Stock stock : stocks) {
            stock.display();
        }
    }

    // Find stock by symbol
    public Stock findStock(String symbol) {

        for (Stock stock : stocks) {

            if (stock.getSymbol().equalsIgnoreCase(symbol)) {
                return stock;
            }
        }

        return null;
    }
}