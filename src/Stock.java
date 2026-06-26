public class Stock {

    private String symbol;
    private String companyName;
    private double price;

    // Constructor
    public Stock(String symbol, String companyName, double price) {
        this.symbol = symbol;
        this.companyName = companyName;
        this.price = price;
    }

    // Getters
    public String getSymbol() {
        return symbol;
    }

    public String getCompanyName() {
        return companyName;
    }

    public double getPrice() {
        return price;
    }

    // Setter
    public void setPrice(double price) {
        this.price = price;
    }

    // Display stock details
    public void display() {
        System.out.println("Stock Symbol : " + symbol);
        System.out.println("Company Name : " + companyName);
        System.out.println("Price        : ₹" + price);
        System.out.println("----------------------------");
    }
}