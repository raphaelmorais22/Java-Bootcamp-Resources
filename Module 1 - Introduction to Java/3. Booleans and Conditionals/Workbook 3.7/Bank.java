import java.util.Scanner;

public class Bank {
    public static void main(String[] args) {
        
        //See Learn the Part for the complete instructions (link in resources folder of Udemy video).  

        Scanner scan = new Scanner(System.in);
        System.out.println("\n****ROYAL BANK OF JAVA****");
        System.out.println("Are you here to get a mortgage? (yes or no)");
        //Task 1 - Pick up the user's decision.
        String userDecision = scan.nextLine();
        if(userDecision.equals("yes")){
             //Task 2 - Print this if the decision is "yes"
             System.out.println("\nGreat! In one line" +
            "\nHow much money do you have in your savings?" +
            "\nAnd, how much do you owe in credit card debt?");
            // Task 3 - Pick up each value 
            double savings = scan.nextDouble();
            double debts = scan.nextDouble();
            // Task 4 - Pick up number of years
            System.out.println("\nHow many years have you worked for?");
            int workedYears = scan.nextInt();
            scan.nextLine();
            System.out.println("What is your name?");
             // Task 5 - Pick up the user's name
            String userName = scan.nextLine();
            if((savings >= 10000)&& (debts < 5000)&&(workedYears >2)){
                 System.out.println("Congratulations "+userName+" You have been approved!");
            }else{
                 System.out.println("Sorry, you are not eligible for a mortgage.");
            }
        }else{
            System.out.println("\nOK. Have a nice day!");

        }
        scan.close();
    }
}
