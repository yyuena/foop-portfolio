public class Lagare{
    public static void main(String[] args) {
        int totalSeconds = 4000;
        int score1 = 85;
        int score2 = 90;
        int score3 = 78;
        
        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;
        
        System.out.println(totalSeconds + " seconds = " + hours + " hr " + minutes + " min " + seconds + " sec");
        
        double average = (double) (score1 + score2 + score3) / 3;
        System.out.println("Average of " + score1 + "," + score2 + "," + score3 + " = " + average);
        
        boolean isEven = totalSeconds % 2 == 0;
        System.out.println("Is " + totalSeconds + " even? " + isEven);
        
    }
}