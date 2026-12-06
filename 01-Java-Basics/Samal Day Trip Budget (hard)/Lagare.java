import java.util.Scanner;

public class Lagare{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        
        final double boatFare = 30.00;
        final double entranceFee = 150.00;
        final double cottagePrice = 1500.00;
        
        String leader = sc.nextLine();
        int people = sc.nextInt();
        int travelMinutes = sc.nextInt();
        double budget = sc.nextDouble();
        
        double boatTotal = boatFare * 2 * people;
        double entranceTotal = entranceFee * people;
        double total = boatTotal + entranceTotal + cottagePrice;
        double perPerson = total / people;
        
        int hours = travelMinutes / 60;
        int minutes = travelMinutes % 60;
        
        boolean withinBudget = perPerson <= budget;
        
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.println("Leader: " + leader);
        System.out.println("Group Size: " + people);
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", boatTotal);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", entranceTotal);
        System.out.printf("%-14s%12.2f%n", "Cottage", cottagePrice);
        System.out.printf("%-14s%12.2f%n", "Total", total);
        System.out.printf("%-14s%12.2f%n", "Per Person", perPerson);
        System.out.println("Travel Time: " + hours + " hr " + minutes + " min");
        System.out.println("Within Budget: " + withinBudget);
    }
}