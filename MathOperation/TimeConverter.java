package MathOperation;
import java.util.Scanner;


/**
 * Write a description of class TimeConverter here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class TimeConverter
{
    public static void main(String[]arg)
    {
     Scanner sc = new Scanner(System.in);
      System.out.println("Enter the time in seconds");
      int  second  = sc.nextInt();
      
      int hours= second / 3600;
      int r = second % 3600;
      int minute= r/ 60;
      int second1 = r %60;
      
      System.out.println("Time in hrs"  + hours + "\n" + "Time in minutes" + minute + "\n" + "time in seconds" + second1 ); 
      
      
      
    }
}