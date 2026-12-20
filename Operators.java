import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double mealCost = sc.nextDouble();
        int tipPercent = sc.nextInt();
        int taxPercent = sc.nextInt();

        double tip = mealCost * tipPercent / 100;
        double tax = mealCost * taxPercent / 100;

        double total = mealCost + tip + tax;

        System.out.println(Math.round(total));

        sc.close();
    }
}
