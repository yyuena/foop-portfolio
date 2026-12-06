import java.util.Scanner;

public class Lagare{
    public static void main(String[] args){
        final double lowestNormal = 18.5;
        final double overWeight = 25.0;
        
        Scanner scanner = new Scanner(System.in);
        
        // user information
        String name = scanner.nextLine();
        double weight = scanner.nextDouble();
        double heightCm = scanner.nextDouble();
        
        // convert height from cm to m
        double heightMeters = heightCm / 100.0;
        
        // compute bmi 
        double bmi = weight / (heightMeters * heightMeters);
    
        // BMI check
        boolean normal = bmi >= lowestNormal && bmi < overWeight;
        
        System.out.printf("Name: %s\n", name);
        System.out.printf("Weight: %.2f kg\n", weight);
        System.out.printf("Height: %.2f m\n", heightMeters);
        System.out.printf("BMI: %.2f\n", bmi);
        System.out.printf("Normal BMI: %b\n", normal);
        
        scanner.close();
    }
}