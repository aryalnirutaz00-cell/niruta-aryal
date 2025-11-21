package MathOperation;
import java.util.Scanner;


/**
 * Write a description of class DaysConverter here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DaysConverter
{
    public static void main(String[]arg)
    {
     Scanner sc = new Scanner(System.in);
      System.out.println("Enter the number of days");
      int days = sc.nextInt();
      
      int year = days/365;
      int r = (year % 365);
      int months = r/30 ;
      int days1 = r%30;
      
      
      System.out.println("days in year" +year+ "\n" + " days in months"+  months +"\n" + "days in days" + days1);
    }
}