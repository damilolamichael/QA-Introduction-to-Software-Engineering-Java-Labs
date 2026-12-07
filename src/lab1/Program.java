package lab1;

import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Utils utils = new Utils();

        int weightInPounds = utils.getInt("Enter your weight in pounds:");
        convertInputToStonesPounds(weightInPounds);
        int weightInKg = utils.getInt("Enter your weight in Kilograms:");
        convertKgStonesPounds(weightInKg);

        int num = utils.getInt("Hello");
        String word = utils.getString("Hello");
        System.out.println("Number entered: " + num);
        System.out.println("Text entered: " + word);

        theLunchQueue();

    }

    public static void theLunchQueue() {
        Utils utils = new Utils();
        String mainCourse = utils.getString("What main dish would you like(Fish, Burgers or veg?");
        int numOfPotatoes = utils.getInt("How many roast potatoes would you like?");
        int numOfBrusselSprouts = utils.getInt("How many Brussel Sprouts would you like?");
        System.out.printf("Hello, your lunch is %s with %d roast potatoes and %d Brussel sprouts.", mainCourse,
                numOfPotatoes, numOfBrusselSprouts);
    }

    public static void convertInputToStonesPounds(int pounds) {
        System.out.printf("You have entered %d%n", pounds);
        int weightInStone = pounds / 14;
        int weightInStoneRemainder = pounds % 14;
        System.out.println(weightInStone + " stones" + " and " + weightInStoneRemainder + " lbs.");
    }

    public static void convertKgStonesPounds(int kg) {
        System.out.printf("You have entered %d%n", kg);
        double weightInPounds = kg * 2.20462;
        int pounds = (int) Math.round(weightInPounds);
        convertInputToStonesPounds(pounds);
    }

}
