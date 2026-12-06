import java.util.Scanner;

void main(){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("How many grades will you input? ");
        int size = sc.nextInt();
        
        int grades[] = new int[size];
        int passCount = 0;
        int failCount = 0;
        
        for (int i = 0; i < grades.length; i++ ){
            System.out.printf("Enter grade " + (i + 1) + ": ");
            grades[i] = sc.nextInt();
            
            if (grades[i] >= 75){
                passCount++;
            } else {
                failCount++;
            }
        }
        
        System.out.println("\nResults:");
        System.out.println("Pass: " + passCount);
        System.out.println("Fail: " + failCount);
    }