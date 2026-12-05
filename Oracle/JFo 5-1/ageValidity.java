import java.util.Scanner; //import tridy

public class ageValidity {
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in); //vytvoreni objektu
        
        System.out.print("Please enter your age: ");
        Integer userAge = sc.nextInt();
        sc.close();

        boolean drivingUnderAge;
        drivingUnderAge  = userAge >= 18;
        System.out.println(drivingUnderAge);
    }
}

//rozdil mezi tridou a objektem:    trida popisuje jake vlastnosti a schopnosti neco ma
//                                  objekt je vec, vytvorena podle tridy