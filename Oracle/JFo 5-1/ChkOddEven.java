import java.util.Scanner;

public class ChkOddEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter your number: ");
        Integer userInt = sc.nextInt();

        sc.close();

        if(userInt % 2 == 0){
            System.out.println("The number " + userInt + " is even");
        }
        else{
            System.out.println("The number " + userInt + " is odd");
        }
    }
}
