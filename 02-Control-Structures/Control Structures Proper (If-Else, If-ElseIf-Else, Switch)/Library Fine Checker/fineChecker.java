import java.util.Scanner;
public class fineChecker{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        
        final String reserve = "R";
        final String filipiana = "F";
        final String circulation = "C";
        
        
        String borrowerName = sc.nextLine();
        String bookType = sc.nextLine();
        int daysOverdue = sc.nextInt();
        
        double ratePerDay;
        if (bookType.equalsIgnoreCase(reserve)){
            ratePerDay = 20.00;
        } 
        else if (bookType.equalsIgnoreCase(filipiana)){
            ratePerDay = 10.00;
        }
        else {
            ratePerDay = 5.00;
        }
        
        double fine = ratePerDay * daysOverdue;
        
        System.out.println("Borrower: " + borrowerName);
        System.out.println("Days Overdue: " + daysOverdue);
        System.out.printf("Fine: P%.2f%n", fine);
        
        
    
        if (fine >= 100.00){
            System.out.println("Borrowing: Suspended");
        } else {
            System.out.println("Borrowing: Allowed");
        }
    
        sc.close();
    }
}