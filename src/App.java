
import java.text.NumberFormat;
import java.util.Scanner;

public class App {

   
   //Exercise 1

   public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int principal = 0;
        float monthlyIntrest = 0;
        int numberOfpayment = 0;

        //Principal
       while (true) {
        System.out.print("Principal: ");
        principal = scanner.nextInt();
        if (principal >= 1000 && principal <= 1_000_000)
            break;
        System.out.println("Enter a value from 1,000 and 1,000,000");
    }

        //Anual Intrest Rate
        while (true) {
            System.out.print("Anual Intrest Rate: ");
           float anualIntestRate = (scanner.nextFloat());
           if (anualIntestRate >= 1 && anualIntestRate <= 30){
            monthlyIntrest = anualIntestRate / 100 / 12;
            break;
        }
        System.out.println("Enetr a value between 1 and 30");
        }

        //Period(Years)
        while (true) {
            System.out.print("Period (Years): ");
            byte period = (scanner.nextByte());
        if (period >= 1 && period <= 30) {
            numberOfpayment = period  * 12;
            break;
        }
            System.out.println("Enter a value between 1 and 30");

    }

        String mortgage = NumberFormat.getCurrencyInstance(). format(principal * ((monthlyIntrest * Math.pow((1 + monthlyIntrest), numberOfpayment)) / (Math.pow(1 + monthlyIntrest, numberOfpayment) - 1)));

        System.out.println("Mortgage: " + mortgage);
    }

        
        /* 
        
        Exercise 2
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Number: ");
            int number = scanner.nextInt();

            if (number % 5 == 0 && number % 3 == 0) {
                System.out.println("FizzBuzz");
            }
            else if (number % 3 == 0) {
                System.out.println("Buzz");
            }
            else if (number % 5 == 0) {
                System.out.println("Fizz");
            }
            else 
                System.out.println(number);
        }
            */


    
} 
