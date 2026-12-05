package lab1;

import java.util.Scanner;

public class Airport {
    public static void main(String[] args) {

        double amountInGBP;
        int currencyChoice;
        char customerType;

        double amountAfterServiceFee = 0.0;
        double amountAfterAirportTax = 0.0;
        double convertedAmount = 0.0;
        // double totalAmountInDollars;
        // double totalAmountInEuro;
        // double totalAmountInYen;

        System.out.println("Enter the amount you want to convert in GBP");
        Scanner sc = new Scanner(System.in);
        amountInGBP = sc.nextDouble();

        System.out.println("Choose a currency 1= USD , 2 = EUR, 3 = JPY ");
        currencyChoice = sc.nextInt();

        System.out.println("Enter the customer type (R = Regular, V = VIP, S = Staff)");
        customerType = Character.toUpperCase(sc.next().charAt(0));

        if (amountInGBP <= 0) {
            System.out.println("amount must be greter than 0");
        } else if (amountInGBP < 100) {
            amountAfterServiceFee = amountInGBP - (amountInGBP * 0.05);
        } else {
            amountAfterServiceFee = amountInGBP - (amountInGBP * 0.025);
        }

        if (customerType == 'R') {
            amountAfterAirportTax = amountAfterServiceFee - (amountAfterServiceFee * 0.1);
        } else if (customerType == 'V') {
            amountAfterAirportTax = amountAfterServiceFee - (amountAfterServiceFee * 0.05);
        } else if (customerType == 'S') {
            amountAfterAirportTax = amountAfterServiceFee;
        } else {
            System.out.println("use either 'R'. 'V' or 'S' ");
            sc.close();
            return;
        }

        switch (currencyChoice) {
            case 1:
                convertedAmount = amountAfterAirportTax * 1.25;
                break;
            case 2:
                convertedAmount = amountAfterAirportTax * 1.15;
                break;
            case 3:
                convertedAmount = amountAfterAirportTax * 180.50;
                break;
            default:
                System.out.println("select either 1,2 0r 3");
                break;
        }

        int finalWholeUnits = (int) convertedAmount;

        System.out.println("Amount after service fee " + amountAfterServiceFee);
        System.out.println("Amount after tax: " + amountAfterAirportTax);
        System.out.println("Final amount is: " + finalWholeUnits);

        sc.close();

    }
}