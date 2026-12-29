import java.util.Random;
import java.util.Scanner;
public class rps {
    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     Random ac=new Random();
     System.out.println("Welcome to rock paper scissor game!");
     while(true){
     System.out.print("Choose between the choices--\n1)Rock\n2)Scissor\n3)Paper\nEnter here:");
     int ui=sc.nextInt();
     int ci=ac.nextInt(1,4);
     System.out.println("computer chooses:" +ci);
     if(ui==ci){
        System.out.println("We have choosen the same");
     }
     else if(ui==1 && ci==2){
        System.out.println("you won");
     }
     else if(ui==1 && ci==3){
        System.out.println("computer won");
     }
     else if(ui==2 && ci==1){
        System.out.println("computer won");
     }
     else if (ui==2 && ci==3){
        System.out.println("you won");
     }
     else if(ui==3 && ci==1){
        System.out.println("computer won");
     }
     else if(ui==3 && ci==2){
        System.out.println("computer won");
     }
     else {
        System.out.println("invalid choice");
     }
     System.out.println("Do you want to play again? (yes/no)");
            String choice = sc.next();

            if (choice.equalsIgnoreCase("no")) {
                System.out.println("Thank you for playing!");
                break;
            }
         }
     sc.close();
     }

 }

