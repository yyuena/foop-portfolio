import java.util.Scanner;
public class weeklyAllowance{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
    final int SCHOOL_DAYS = 5;
    
    String name = sc.nextLine();
    double weeklyMoney = sc.nextDouble();
    
    // calcu
    double dailyAllowance = (double) weeklyMoney / SCHOOL_DAYS;
    
    System.out.println("Name: " + name);
    System.out.printf("Weekly Allowance: P%.2f%n", weeklyMoney);
    System.out.printf("Daily Allowance: P%.2f%n", dailyAllowance);
    
        sc.close();

    }
}