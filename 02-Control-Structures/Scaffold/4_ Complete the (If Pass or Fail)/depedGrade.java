import java.util.Scanner;
public class depedGrade{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        
        // constant
        final int passingGrade = 75;
        
        // user input
        String studentName = sc.nextLine();
        int studentGrade = sc.nextInt();
        
        // output
        System.out.println("Name: " + studentName);
        System.out.printf("Grade: %d\n", studentGrade);
        
        // if else
        if (studentGrade >= passingGrade){
            System.out.println("Remarks: Passed");
        } else {
            System.out.println("Remarks: Failed");
        }
        
        sc.close();
    }
}