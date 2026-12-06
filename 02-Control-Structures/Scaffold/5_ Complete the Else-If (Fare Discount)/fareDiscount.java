import java.util.Scanner;
public class fareDiscount{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        
        // constant
        final double minimumFare = 13.00;
        
        String passengerType = sc.nextLine();
        
        if (passengerType.equals("S")){
            System.out.println("Passenger: Student");
            System.out.printf("Fare: P%.2f%n", minimumFare - (minimumFare * 0.20));
       
        } else if (passengerType.equals("C")){
            System.out.println("Passenger: Senior Citizen");
            System.out.printf("Fare: P%.2f%n", minimumFare - (minimumFare * 0.20));
       
        } else if (passengerType.equals("P")){
           System.out.println("Passenger: PWD");
           System.out.printf("Fare: P%.2f%n", minimumFare - (minimumFare * 0.20));
            
        } else if (passengerType.equals("R")){
             System.out.println("Passenger: Regular");
             System.out.printf("Fare: P%.2f%n", minimumFare);
             
        }
        
        sc.close();

     }
}
        
        
        
        
        