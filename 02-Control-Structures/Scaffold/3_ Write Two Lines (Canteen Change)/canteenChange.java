import java.util.Scanner;
public class canteenChange{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        
        double priceMeal = sc.nextDouble();
        double quantity = sc.nextDouble();
        double cashGiven = sc.nextDouble();
        
        double totalPrice = priceMeal * quantity;
        double change = cashGiven - totalPrice;
        
        System.out.printf("Total: P%.2f%n", totalPrice);
        System.out.printf("Cash: P%.2f%n", cashGiven);
        System.out.printf("Change: P%.2f%n", change);
        
        sc.close();
    }
}