//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.*;

class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);

    static HashMap<String, Stock> stocks = new HashMap<>();
    static HashMap<String, Integer> portfolio = new HashMap<>();

    static ArrayList<String> transactions = new ArrayList<>();

    static double balance = 100000;

    public static void main(String[] args) {

        stocks.put("TCS", new Stock("TCS", 3500));
        stocks.put("INFY", new Stock("INFY", 1500));
        stocks.put("WIPRO", new Stock("WIPRO", 500));
        stocks.put("RELIANCE", new Stock("RELIANCE", 2500));

        int choice;

        do {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Stock Market");
            System.out.println("2. Buy Stocks");
            System.out.println("3. Sell Stocks");
            System.out.println("4. View Portfolio");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
            } else {
                System.out.println("Please enter a valid number!");
                sc.next();
                choice = 0;
            }

            switch (choice) {
                case 1:
                    viewStocks();
                    break;

                case 2:
                    buyStocks();
                    break;

                case 3:
                    sellStocks();
                    break;

                case 4:
                    viewPortfolio();
                    break;

                case 5:
                    viewTransactions();
                    break;

                case 6:
                    System.out.println("Thank you for using Stock Trading Platform!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }

    static void viewStocks() {

        System.out.println("\n--- STOCK MARKET ---");

        for (Stock s : stocks.values()) {
            System.out.println(s.name + " : Rs." + s.price);
        }

        System.out.println("Available Balance: Rs." + balance);
    }

    static void buyStocks() {

        System.out.print("Enter stock name: ");
        String name = sc.next().toUpperCase();

        if (!stocks.containsKey(name)) {
            System.out.println("Stock not found!");
            return;
        }

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        double total = stocks.get(name).price * quantity;

        if (total > balance) {
            System.out.println("Insufficient balance!");
            return;
        }

        balance -= total;

        portfolio.put(name,
                portfolio.getOrDefault(name, 0) + quantity);

        transactions.add("Bought " + quantity + " shares of " + name);

        System.out.println("Stock purchased successfully!");
        System.out.println("Total Amount: Rs." + total);
    }

    static void sellStocks() {

        System.out.print("Enter stock name: ");
        String name = sc.next().toUpperCase();

        if (!portfolio.containsKey(name)) {
            System.out.println("You do not own this stock!");
            return;
        }

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        int owned = portfolio.get(name);

        if (quantity <= 0 || quantity > owned) {
            System.out.println("Invalid quantity!");
            return;
        }

        double total = stocks.get(name).price * quantity;

        balance += total;

        portfolio.put(name, owned - quantity);

        if (portfolio.get(name) == 0) {
            portfolio.remove(name);
        }

        transactions.add("Sold " + quantity + " shares of " + name);

        System.out.println("Stock sold successfully!");
        System.out.println("Amount Received: Rs." + total);
    }

    static void viewPortfolio() {

        System.out.println("\n--- MY PORTFOLIO ---");

        double portfolioValue = 0;

        if (portfolio.isEmpty()) {
            System.out.println("No stocks purchased yet.");
        }

        for (String name : portfolio.keySet()) {

            int quantity = portfolio.get(name);

            double value = stocks.get(name).price * quantity;

            portfolioValue += value;

            System.out.println(name + " | Quantity: "
                    + quantity + " | Value: Rs." + value);
        }

        System.out.println("Cash Balance: Rs." + balance);
        System.out.println("Portfolio Value: Rs." + portfolioValue);
        System.out.println("Total Account Value: Rs."
                + (balance + portfolioValue));
    }

    static void viewTransactions() {

        System.out.println("\n--- TRANSACTION HISTORY ---");

        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        for (String transaction : transactions) {
            System.out.println(transaction);
        }
    }
}
