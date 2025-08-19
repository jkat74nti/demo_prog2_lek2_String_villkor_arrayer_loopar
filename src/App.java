
import java.util.Random;
import java.util.Scanner;
public class App {

    public static void main(String[] args) throws Exception 
    {
        Scanner tb = new Scanner(System.in);
        System.out.println("Hello, World!");
        Random tärning = new Random();
        int[] massa_tal = new int[5];

        System.out.print("Vad heter du: ");
        String namn = tb.nextLine();

        if(namn.equalsIgnoreCase("admin"))
        {
            
            System.out.println("Du har root access, grattis!!");
        }
        for (int i = 0; i < massa_tal.length; i++) {
             // massa_tal[i]=tärning.nextInt(5)+1;
            System.out.print(namn+"! ange ett tal NU: ") ;
             massa_tal[i]=tb.nextInt();
             System.out.println();
        }
        
        for (int i = 0; i < massa_tal.length; i++) {
            System.out.println("platsen "+i+" har värdet "+massa_tal[i] );
        }

        tb.close();

        // if(tal==3)
        // {
        //     System.out.println("Tal är 3");
        // }
        // else if(tal>3 )
        // {
        //     System.out.println("tal är större än 3");
        // }
        // else{
        //     System.out.println("TAlet är mindre än 3");
        // }
        

    }

}
