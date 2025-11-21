
import java.util.Scanner;

/**
 * Write a description of class Userinput here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class UserInput
{
    public static void main(String[]arg)
    { 
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter the first number");
      int firstNum = sc.nextInt();//we can use var also instead of int
      System.out.println("Enter the second number");
      int secondNum = sc.nextInt();
      
      int sum = firstNum + secondNum;
      System.out.println("The sum of two value is" + sum);
      
       int greater = (firstNum > secondNum)?firstNum:secondNum;
        System.out.println("Greater number is " + greater);
        sc.close();
    }
    
}