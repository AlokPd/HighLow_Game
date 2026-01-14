/* 
  Dice High Low Game
  Alok Poudel
  09/15/2023
*/

import java.util.*;

public class HighLowGame {
    
    public static void main(String[] args) {
        
        Random dieThrow = new Random();
        
        // Dice rolled for user 
        int dieI = (dieThrow.nextInt(6)+1);
        int dieII = (dieThrow.nextInt(6)+1);
        int dieIII = (dieThrow.nextInt(6)+1);
        int dieIV = (dieThrow.nextInt(6)+1);
        int dieV = (dieThrow.nextInt(6)+1);
        int sum = (dieI + dieII + dieIII + dieIV + dieV);
        
        System.out.println("\nYou rolled the following values: ");
        System.out.println("die 1 --> "+ (dieI));
        System.out.println("die 2 --> "+ (dieII));
        System.out.println("die 3 --> "+ (dieIII));
        System.out.println("die 4 --> "+ (dieIV));
        System.out.println("die 5 --> "+ (dieV));
        System.out.println("Which totals to "+sum+"\n");
        
        Scanner scanner = new Scanner(System.in);
        String prompt  = "Please enter H if you think your roll will be"
                         + " higher or";
               prompt += "\n\t     L if you think your roll will be lower";
        System.out.println(prompt);
        System.out.print("--> ");
        String guess = scanner.next();
        
        Random dieThrowII = new Random();
        
        //Dice rolled for Computer
        int dieVI = (dieThrowII.nextInt(6)+1);
        int dieVII = (dieThrowII.nextInt(6)+1);
        int dieVIII = (dieThrowII.nextInt(6)+1);
        int dieIX = (dieThrowII.nextInt(6)+1);
        int dieX = (dieThrowII.nextInt(6)+1);
        int sumComp = (dieVI + dieVII + dieVIII + dieIX + dieX);
        
        System.out.println("\nComputer rolled the following values: ");
        System.out.println("die 1 --> "+ (dieVI));
        System.out.println("die 2 --> "+ (dieVII));
        System.out.println("die 3 --> "+ (dieVIII));
        System.out.println("die 4 --> "+ (dieIX));
        System.out.println("die 5 --> "+ (dieX));
        System.out.println("Which totals to "+sumComp+"\n"); 
        
        if (guess.equals("H")) {
            if (sumComp < sum) {
                System.out.println("You called \"Higher\" correctly and "
                        + "scored plus one point");
            } 
            else {
                System.out.println("You called \"Higher\" which is incorrect"
                        + " and lose one point");
            }
        } 
        else if (guess.equals("L")) {
            if (sumComp > sum) {
                System.out.println("You called \"Lower\" correctly and "
                        + "scored plus one point");
            } 
            else {
                System.out.println("You called \"Lower\" which is incorrect"
                        + " and lose one point");
            }
        } 
        else {
            System.out.println("\nPLease input either \"H\" or \"L\"\n\n");
        }
        
        System.out.println("\nProgram completed its tasks and is now Ending\n");
    }
}
