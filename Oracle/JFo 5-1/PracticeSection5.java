import java.util.Scanner;

public class PracticeSection5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double waveLength = sc.nextInt();

        sc.close();
        
        if(waveLength >= 380 && waveLength <= 450){
            System.out.println("Violet");
        }
        else if(waveLength >= 451 && waveLength <= 495){
            System.out.println("Blue");
        }
        else if(waveLength >= 495 && waveLength <= 570){
            System.out.println("Green");
        }
        else if(waveLength >= 571 && waveLength <= 590){
            System.out.println("Yellow");
        }
        else if(waveLength >= 591 && waveLength <= 620){
            System.out.println("Orange");
        }
        else if(waveLength >= 621 && waveLength <= 750){
            System.out.println("Red");
        }
        else{
            System.out.println("Wrong number");
        }
    }
}