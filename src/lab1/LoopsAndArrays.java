package lab1;

public class LoopsAndArrays {

    static int[] numbers = { 1, 3, -5, 7, 0, 4, 6, 8 };
    static int sum = 0;
    
    public static void main(String[] args) {
        System.out.println("Sum: " + sum());
        System.out.println("Average: " + average());
        System.out.println("minimmumNumber: " + minimmumNumber());
        System.out.println("maximumNumber: " + maximumNumber());
        System.out.println("indexOfNumberZero: " + indexOfNumberZero());

    }
    
    public static int sum() {

        for (int i = 0; i < numbers.length; i++) {
            sum = sum + numbers[i];
        }
        return (sum);
    }

    public static double average() {
        return sum() / (numbers.length);
    }

    public static int minimmumNumber() {
        int minimumNumber = numbers[0];
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] < minimumNumber) {
                minimumNumber = numbers[i];
            }
        }
        return minimumNumber;
    }

    public static int maximumNumber() {
        int maximumNumber = numbers[0];
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > maximumNumber) {
                maximumNumber = numbers[i];
            }
        }
        return maximumNumber;
    }

    public static int indexOfNumberZero() {
        int indexOfNumberZero = numbers[1];
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == 0) {
                indexOfNumberZero = i;
                break;
            }
        }
        return indexOfNumberZero;

    }
}