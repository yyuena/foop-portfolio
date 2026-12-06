import java.util.Scanner;

void main(){
    Scanner sc = new Scanner(System.in);
    
    int[] favoriteNumbers = new int[5];
    
    for(int i = 0; i < 5; i++){
        favoriteNumbers[i] = sc.nextInt();
        
    }
        
        System.out.println("Your favorite numbers are:");
        for(int i = 0; i < 5; i++){
            System.out.printf("Number %d: %d%n", i + 1, favoriteNumbers[i]);
    }
}
