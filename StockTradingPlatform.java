import java.util.ArrayList;
import java.util.Scanner;

class Stock{

    String name;
    double price;

    Stock(String name, double price){
        this.name = name;
        this.price = price;
    }
}

class User{

    String userName;
    double balance;

    ArrayList<String> portfolio = new ArrayList<>();
    ArrayList<Integer> quantity = new ArrayList<>();

    User(String userName, double balance){
        this.userName = userName;
        this.balance = balance;
    }


    void buyStock(Stock stock, int qty){

        double total = stock.price * qty;

        if(balance >= total){
            balance = balance - total;

            portfolio.add(stock.name);
            quantity.add(qty);

            System.out.println("\nSuccessfully bought" + qty + " Shares of " + stock.name);
        }else {
            System.out.println("\nInsufficient balance.");
        }
    }


    void sellStock(String stockName, int qty){

        for(int i=0; i<portfolio.size(); i++){
            
            if(portfolio.get(i).equalsIgnoreCase(stockName)){

                if(quantity.get(i) >= qty){

                    quantity.set(i, quantity.get(i)-qty);

                    balance = balance + qty * 100;

                    System.out.println("\nStock Sold Successfully");

                    return;
                }
                
            }
        }

        System.out.println("\n Stock not available");
    }


    void showPortfolio(){

        System.out.println("\n =====PORTFOLIO=====");

        if(portfolio.isEmpty()){

            System.out.println("No stocks purchased.");

            return;
        }

        for(int i=0; i<portfolio.size(); i++){

            System.out.println(portfolio.get(i) + ">" + quantity.get(i) + "shares");

        }

        System.out.println("\n Current Balance: $" + balance);
    }
}




public class StockTradingPlatform {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        Stock tcs = new Stock("TCS", 4200);

        Stock reliance = new Stock("Reliance", 1500);

        Stock infosys = new Stock("Infosys", 1800);

        User user = new User("Investor", 100000);

        int choice;

        do { 
          
            System.out.println("1. View Market");

            System.out.println("2. Buy Stock");

            System.out.println("3. Sell Stock");

            System.out.println("4. View Portfolio");

            System.out.println("5. Exit");

            System.out.println("\n Enter Choice: ");

            choice = sc.nextInt();

            switch(choice){

                case 1:
                    System.out.println("\n Market Data");

                    System.out.println("1. TCS = 4200");

                    System.out.println("2. Reliance = 1500");

                    System.out.println("3. Infosys = 1800");

                    break;

                case 2:
                    System.out.println("\nChoose Stock");

                    System.out.println("1. TCS");

                    System.out.println("2. Reliance");

                    System.out.println("3.Infosys");

                    int stockChoice = sc.nextInt();

                    System.out.print("Quantity: ");

                    int qty = sc.nextInt();

                    if(stockChoice == 1)
                        user.buyStock(tcs, qty);

                    else if(stockChoice == 2)
                        user.buyStock(reliance, qty);

                    else if(stockChoice == 3)
                        user.buyStock(infosys, qty);

                    break;

                case 3:
                    sc.nextLine();

                    System.out.println("Stock Name: ");

                    String name = sc.nextLine();

                    System.out.println("Quantity: ");

                    int sellQty = sc.nextInt();

                    user.sellStock(name, sellQty);

                    break;

                case 4:
                    user.showPortfolio();

                    break;

                case 5:
                    System.out.println("\nThank You!");

                    break;

                default:

                    System.out.println("\nInvalid Choice");
    
            }

        } while(choice != 5);
            

            sc.close();
    }
}