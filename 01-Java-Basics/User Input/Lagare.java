import java.util.Scanner;

public class Lagare{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        final double writtenWeight = 0.20;
        final double performanceWeight = 0.50;
        final double examWeight = 0.30;
        final double passingGrade = 75.0;
        
        System.out.print("Enter your name: ");
        String name = input.nextLine();
        
        System.out.print("Written Work: ");
        double ww = input.nextDouble();
        
        System.out.print("Performance Task: ");
        double pt = input.nextDouble();
        
        double gradeBeforeExam = (ww * writtenWeight) + (pt * performanceWeight);
        double examScoreNeeded = (passingGrade - gradeBeforeExam) / examWeight;
        double highestPossibleGrade = gradeBeforeExam + (100.0 * examWeight);
        
        System.out.printf("Name: %s\n", name);
        System.out.printf("Written Work: %.2f\n", ww);
        System.out.printf("Performance Task: %.2f\n", pt);
        System.out.printf("Grade Before Exam: %.2f\n", gradeBeforeExam);
        System.out.printf("Exam Score Needed: %.2f\n", examScoreNeeded);
        System.out.printf("Highest Possible Grade: %.2f\n", highestPossibleGrade);
     
        input.close();
    }
    
}