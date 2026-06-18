import java.util.Scanner;

class CurrencyConverter {
    
    double convert(String from, String to, double amount) {
        
        if(from.equals("USD") && to.equals("INR")) {
            return amount * 83;
        }
        else if(from.equals("INR") && to.equals("USD")) {
            return amount / 83;
        }
        else if(from.equals("USD") && to.equals("EUR")) {
            return amount * 0.92;
        }
        else if(from.equals("EUR") && to.equals("USD")) {
            return amount / 0.92;
        }
        else if(from.equals("INR") && to.equals("EUR")) {
            return amount * 0.011;
        }
        else if(from.equals("EUR") && to.equals("INR")) {
            return amount * 90;
        }
        else {
            return -1;
        }
    }
}

public class GlobalCurrencyConverter {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        CurrencyConverter c = new CurrencyConverter();

        System.out.println("===== Global Currency Converter =====");

        System.out.println("Available Currencies:");
        System.out.println("USD");
        System.out.println("INR");
        System.out.println("EUR");

        System.out.print("Enter From Currency: ");
        String from = sc.next().toUpperCase();

        System.out.print("Enter To Currency: ");
        String to = sc.next().toUpperCase();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        double result = c.convert(from, to, amount);

        if(result == -1) {
            System.out.println("Currency conversion not available.");
        } else {
            System.out.println(amount + " " + from + " = " + result + " " + to);
        }

        sc.close();
    }
}