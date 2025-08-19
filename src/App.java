import java.util.Random;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Random tal = new Random();
        int b = tal.nextInt(5);
        int[] shomme  = new int[5];
        Scanner tangent = new Scanner(System.in);

        System.out.print("vad heter du?");
        String namn = tangent.nextLine();

        if (namn.equalsIgnoreCase("admin")){

            System.out.println("Välkommen admin!");
        }

        for (int i = 0; i < shomme.length; i++) {
           // shomme[i] = tal.nextInt (15);
           System.out.println("skriv ett tal i shomme");
           shomme[i] = tangent.nextInt();
           
        }
        for(int i = 0; i < shomme.length; i++) {
            System.out.println(shomme[i] + " är ett tal i shomme");
        }


        if (b == 3) {
            System.out.println("b är "+ b);
        }
        else if(b> 3){
            System.out.println("b är större än 3");
            System.out.println("b är " + b);
        }
        else{
            System.out.println("b är mindre än 3");
            System.out.println("b är " + b);
        }
        tangent.close();
    }

}